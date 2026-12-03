package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rg5 extends e implements zr7, rr5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public TLRPC.InputFile G;
    public TLRPC.InputFile H;
    public TLRPC.VideoSize I;
    public String J;
    public double K;
    public ArrayList L;
    public boolean M;
    public boolean N;
    public sr5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public k79 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public lg4 Y;
    public qg5 Z;
    public pg5 a;
    public lc9 b;
    public nw3 c;
    public jc0 d;
    public y81 e;
    public ej1 f;
    public AnimatorSet h;
    public fj1 n;
    public final oc0 r;
    public FrameLayout s;
    public qs4 w;
    public m8 x;
    public Drawable y;

    public rg5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new oc0((rtb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void J(float f) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        fj1 fj1Var = this.n;
        if (fj1Var == null) {
            return;
        }
        fj1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.H6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(oj7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = yg7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof ug5) {
                            ((ug5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ds7.S) {
            this.W = 0;
            this.N = false;
            qs4 qs4Var = this.w;
            if (qs4Var != null) {
                qs4Var.f(false, true);
            }
            nw3 nw3Var = this.c;
            if (nw3Var != null) {
                nw3Var.setEnabled(true);
            }
        } else if (i == ds7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            qg5 qg5Var = this.Z;
            if (qg5Var != null) {
                qg5Var.a(this, longValue);
            } else {
                ds7.f(this.currentAccount).k(ds7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new bw1(bundle), true);
            }
            if (this.G != null || this.H != null || this.I != null) {
                getMessagesController().z(longValue, null, this.G, this.H, this.I, this.K, this.J, this.E, this.F, null);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.O.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.O.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (z2) {
            this.h = new AnimatorSet();
            if (z) {
                this.n.setVisibility(0);
                AnimatorSet animatorSet2 = this.h;
                ej1 ej1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ej1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                ej1 ej1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ej1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new zh4((byte) 6, this, z));
            this.h.start();
            return;
        }
        ej1 ej1Var3 = this.f;
        if (z) {
            ej1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        ej1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final hi8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oi));
        arrayList.add(new wub(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Pi));
        arrayList.add(new wub(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        arrayList.add(new wub(this.b, 4, new Class[]{ug5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        return arrayList;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.O.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        nw3 nw3Var = this.c;
        if (nw3Var != null && nw3Var.e) {
            if (z) {
                nw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        rg5 rg5Var;
        ds7.f(this.currentAccount).b(this, 2);
        ds7.f(this.currentAccount).b(this, ds7.R);
        ds7.f(this.currentAccount).b(this, ds7.S);
        sr5 sr5Var = new sr5(2, true, true);
        this.O = sr5Var;
        sr5Var.a = this;
        sr5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = t5f.c(i, 1, longArray[i], this.L);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.L.size(); i2++) {
            Long l = (Long) this.L.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            rg5Var = this;
            oj7.a0(this.currentAccount).a.c(new y95(rg5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ue4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                rg5Var.getMessagesController().h4((TLRPC.User) obj, true, false);
            }
        } else {
            rg5Var = this;
        }
        rg5Var.X = rg5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, 2);
        ds7.f(this.currentAccount).n(this, ds7.R);
        ds7.f(this.currentAccount).n(this, ds7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            nw3Var.q();
        }
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            nw3Var.u();
        }
        this.O.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.O.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            nw3Var.v();
        }
        pg5 pg5Var = this.a;
        if (pg5Var != null) {
            pg5Var.f();
        }
        this.O.k();
        ol.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            qs4 qs4Var = this.w;
            if (qs4Var != null) {
                qs4Var.updateColors();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            lc9 lc9Var = this.b;
            if (lc9Var != null) {
                lc9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            nw3 nw3Var = this.c;
            if (nw3Var != null && nw3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(wtb.G6));
                this.c.getEditText().v(getThemedColor(wtb.k6), getThemedColor(wtb.l6), getThemedColor(wtb.p7));
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            nw3 nw3Var = this.c;
            gw3 gw3Var = nw3Var.a;
            gw3Var.requestFocus();
            mw3 mw3Var = nw3Var.Q;
            if (mw3Var != null) {
                ((w22) ((rfd) mw3Var).a).v(gw3Var);
            } else {
                ol.F3(gw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        sr5 sr5Var = this.O;
        if (sr5Var != null) {
            sr5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            nw3 nw3Var = this.c;
            if (nw3Var != null) {
                nw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        sr5 sr5Var = this.O;
        if (sr5Var != null && (str = sr5Var.f) != null) {
            bundle.putString("path", str);
        }
        nw3 nw3Var = this.c;
        if (nw3Var != null) {
            String obj = nw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }
}

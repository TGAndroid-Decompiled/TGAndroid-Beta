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
public final class ah5 extends e implements nt7, as5 {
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
    public bs5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public u89 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public wg4 Y;
    public zg5 Z;
    public yg5 a;
    public td9 b;
    public pw3 c;
    public kc0 d;
    public z81 e;
    public ej1 f;
    public AnimatorSet h;
    public fj1 n;
    public final pc0 r;
    public FrameLayout s;
    public at4 w;
    public n8 x;
    public Drawable y;

    public ah5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new pc0((hvb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void I(float f) {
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
        pl.e3(new zi1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.H6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.n6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(ak7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = kh7.u5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof dh5) {
                            ((dh5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == rt7.U) {
            this.W = 0;
            this.N = false;
            at4 at4Var = this.w;
            if (at4Var != null) {
                at4Var.f(false, true);
            }
            pw3 pw3Var = this.c;
            if (pw3Var != null) {
                pw3Var.setEnabled(true);
            }
        } else if (i == rt7.T) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            zg5 zg5Var = this.Z;
            if (zg5Var != null) {
                zg5Var.a(this, longValue);
            } else {
                rt7.f(this.currentAccount).k(rt7.s, new Object[0]);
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
            this.h.addListener(new ki4((byte) 6, this, z));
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
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Oi));
        arrayList.add(new lwb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Pi));
        arrayList.add(new lwb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
        arrayList.add(new lwb(this.b, 4, new Class[]{dh5.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.Ri));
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
        pw3 pw3Var = this.c;
        if (pw3Var != null && pw3Var.e) {
            if (z) {
                pw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ah5 ah5Var;
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.T);
        rt7.f(this.currentAccount).b(this, rt7.U);
        bs5 bs5Var = new bs5(2, true, true);
        this.O = bs5Var;
        bs5Var.a = this;
        bs5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = iwe.c(i, 1, longArray[i], this.L);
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
            ah5Var = this;
            ak7.a0(this.currentAccount).a.b(new ia5(ah5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ef4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ah5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        } else {
            ah5Var = this;
        }
        ah5Var.X = ah5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.T);
        rt7.f(this.currentAccount).n(this, rt7.U);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            pw3Var.q();
        }
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            pw3Var.u();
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
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            pw3Var.v();
        }
        yg5 yg5Var = this.a;
        if (yg5Var != null) {
            yg5Var.f();
        }
        this.O.k();
        pl.X2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            at4 at4Var = this.w;
            if (at4Var != null) {
                at4Var.updateColors();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            td9 td9Var = this.b;
            if (td9Var != null) {
                td9Var.D1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            pw3 pw3Var = this.c;
            if (pw3Var != null && pw3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(lvb.G6));
                this.c.getEditText().v(getThemedColor(lvb.k6), getThemedColor(lvb.l6), getThemedColor(lvb.p7));
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pw3 pw3Var = this.c;
            iw3 iw3Var = pw3Var.a;
            iw3Var.requestFocus();
            ow3 ow3Var = pw3Var.Q;
            if (ow3Var != null) {
                ((w22) ((ghd) ow3Var).a).v(iw3Var);
            } else {
                pl.G3(iw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        bs5 bs5Var = this.O;
        if (bs5Var != null) {
            bs5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            pw3 pw3Var = this.c;
            if (pw3Var != null) {
                pw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        bs5 bs5Var = this.O;
        if (bs5Var != null && (str = bs5Var.f) != null) {
            bundle.putString("path", str);
        }
        pw3 pw3Var = this.c;
        if (pw3Var != null) {
            String obj = pw3Var.getText().toString();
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

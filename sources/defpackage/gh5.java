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
public final class gh5 extends e implements ut7, hs5 {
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
    public is5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public d99 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public ah4 Y;
    public fh5 Z;
    public eh5 a;
    public ce9 b;
    public tw3 c;
    public pc0 d;
    public e91 e;
    public kj1 f;
    public AnimatorSet h;
    public lj1 n;
    public final uc0 r;
    public FrameLayout s;
    public ct4 w;
    public o8 x;
    public Drawable y;

    public gh5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new uc0((nvb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void I(float f) {
        lj1 lj1Var = this.n;
        if (lj1Var == null) {
            return;
        }
        lj1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        lj1 lj1Var = this.n;
        if (lj1Var == null) {
            return;
        }
        lj1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.H6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh5.createView(android.content.Context):android.view.View");
    }

    public final void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(gk7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = qh7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof jh5) {
                            ((jh5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == yt7.U) {
            this.W = 0;
            this.N = false;
            ct4 ct4Var = this.w;
            if (ct4Var != null) {
                ct4Var.f(false, true);
            }
            tw3 tw3Var = this.c;
            if (tw3Var != null) {
                tw3Var.setEnabled(true);
            }
        } else if (i == yt7.T) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            fh5 fh5Var = this.Z;
            if (fh5Var != null) {
                fh5Var.a(this, longValue);
            } else {
                yt7.f(this.currentAccount).k(yt7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new gw1(bundle), true);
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

    @Override
    public final boolean e() {
        return true;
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
                kj1 kj1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(kj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                kj1 kj1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(kj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new oi4((byte) 6, this, z));
            this.h.start();
            return;
        }
        kj1 kj1Var3 = this.f;
        if (z) {
            kj1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        kj1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mi));
        arrayList.add(new swb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ni));
        arrayList.add(new swb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
        arrayList.add(new swb(this.b, 4, new Class[]{jh5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.Pi));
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
        tw3 tw3Var = this.c;
        if (tw3Var != null && tw3Var.e) {
            if (z) {
                tw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        gh5 gh5Var;
        yt7.f(this.currentAccount).b(this, 2);
        yt7.f(this.currentAccount).b(this, yt7.T);
        yt7.f(this.currentAccount).b(this, yt7.U);
        is5 is5Var = new is5(2, true, true);
        this.O = is5Var;
        is5Var.a = this;
        is5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = o7f.c(i, 1, longArray[i], this.L);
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
            gh5Var = this;
            gk7.a0(this.currentAccount).a.b(new oa5(gh5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                gh5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        } else {
            gh5Var = this;
        }
        gh5Var.X = gh5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, 2);
        yt7.f(this.currentAccount).n(this, yt7.T);
        yt7.f(this.currentAccount).n(this, yt7.U);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            tw3Var.q();
        }
        ul.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            tw3Var.u();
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
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            tw3Var.v();
        }
        eh5 eh5Var = this.a;
        if (eh5Var != null) {
            eh5Var.f();
        }
        this.O.k();
        ul.X2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ct4 ct4Var = this.w;
            if (ct4Var != null) {
                ct4Var.updateColors();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            ce9 ce9Var = this.b;
            if (ce9Var != null) {
                ce9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            tw3 tw3Var = this.c;
            if (tw3Var != null && tw3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(svb.G6));
                this.c.getEditText().v(getThemedColor(svb.k6), getThemedColor(svb.l6), getThemedColor(svb.p7));
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            tw3 tw3Var = this.c;
            mw3 mw3Var = tw3Var.a;
            mw3Var.requestFocus();
            sw3 sw3Var = tw3Var.Q;
            if (sw3Var != null) {
                ((b32) ((in6) sw3Var).a).w(mw3Var);
            } else {
                ul.G3(mw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        is5 is5Var = this.O;
        if (is5Var != null) {
            is5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            tw3 tw3Var = this.c;
            if (tw3Var != null) {
                tw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        is5 is5Var = this.O;
        if (is5Var != null && (str = is5Var.f) != null) {
            bundle.putString("path", str);
        }
        tw3 tw3Var = this.c;
        if (tw3Var != null) {
            String obj = tw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }
}

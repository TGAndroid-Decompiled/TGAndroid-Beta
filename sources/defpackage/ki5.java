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
public final class ki5 extends e implements zu7, lt5 {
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
    public mt5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public ia9 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public eh4 Y;
    public ji5 Z;
    public ii5 a;
    public hf9 b;
    public xw3 c;
    public uc0 d;
    public k91 e;
    public oj1 f;
    public AnimatorSet h;
    public pj1 n;
    public final zc0 r;
    public FrameLayout s;
    public it4 w;
    public o8 x;
    public Drawable y;

    public ki5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new zc0((iwb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void J(float f) {
        pj1 pj1Var = this.n;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        pj1 pj1Var = this.n;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.H6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.n6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki5.createView(android.content.Context):android.view.View");
    }

    public final void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(ml7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = xi7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof ni5) {
                            ((ni5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == dv7.U) {
            this.W = 0;
            this.N = false;
            it4 it4Var = this.w;
            if (it4Var != null) {
                it4Var.f(false, true);
            }
            xw3 xw3Var = this.c;
            if (xw3Var != null) {
                xw3Var.setEnabled(true);
            }
        } else if (i == dv7.T) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ji5 ji5Var = this.Z;
            if (ji5Var != null) {
                ji5Var.a(this, longValue);
            } else {
                dv7.f(this.currentAccount).k(dv7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new kw1(bundle), true);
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
                oj1 oj1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                oj1 oj1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(oj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new si4((byte) 6, this, z));
            this.h.start();
            return;
        }
        oj1 oj1Var3 = this.f;
        if (z) {
            oj1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        oj1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mi));
        arrayList.add(new nxb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ni));
        arrayList.add(new nxb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        arrayList.add(new nxb(this.b, 4, new Class[]{ni5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.Pi));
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
        xw3 xw3Var = this.c;
        if (xw3Var != null && xw3Var.e) {
            if (z) {
                xw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ki5 ki5Var;
        dv7.f(this.currentAccount).b(this, 2);
        dv7.f(this.currentAccount).b(this, dv7.T);
        dv7.f(this.currentAccount).b(this, dv7.U);
        mt5 mt5Var = new mt5(2, true, true);
        this.O = mt5Var;
        mt5Var.a = this;
        mt5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = i8f.c(i, 1, longArray[i], this.L);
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
            ki5Var = this;
            ml7.a0(this.currentAccount).a.b(new tb5(ki5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                mf4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ki5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        } else {
            ki5Var = this;
        }
        ki5Var.X = ki5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, 2);
        dv7.f(this.currentAccount).n(this, dv7.T);
        dv7.f(this.currentAccount).n(this, dv7.U);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            xw3Var.q();
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            xw3Var.u();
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
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            xw3Var.v();
        }
        ii5 ii5Var = this.a;
        if (ii5Var != null) {
            ii5Var.f();
        }
        this.O.k();
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            it4 it4Var = this.w;
            if (it4Var != null) {
                it4Var.updateColors();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            hf9 hf9Var = this.b;
            if (hf9Var != null) {
                hf9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            xw3 xw3Var = this.c;
            if (xw3Var != null && xw3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(nwb.G6));
                this.c.getEditText().v(getThemedColor(nwb.k6), getThemedColor(nwb.l6), getThemedColor(nwb.p7));
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            xw3 xw3Var = this.c;
            rw3 rw3Var = xw3Var.a;
            rw3Var.requestFocus();
            ww3 ww3Var = xw3Var.Q;
            if (ww3Var != null) {
                ((f32) ((oo6) ww3Var).a).w(rw3Var);
            } else {
                bm.H3(rw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        mt5 mt5Var = this.O;
        if (mt5Var != null) {
            mt5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            xw3 xw3Var = this.c;
            if (xw3Var != null) {
                xw3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        mt5 mt5Var = this.O;
        if (mt5Var != null && (str = mt5Var.f) != null) {
            bundle.putString("path", str);
        }
        xw3 xw3Var = this.c;
        if (xw3Var != null) {
            String obj = xw3Var.getText().toString();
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

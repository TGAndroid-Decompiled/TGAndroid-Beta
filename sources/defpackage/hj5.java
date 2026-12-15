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
public final class hj5 extends e implements ov7, iu5 {
    public TLRPC.InputFile E;
    public TLRPC.InputFile F;
    public TLRPC.VideoSize G;
    public String H;
    public double I;
    public ArrayList J;
    public boolean K;
    public boolean L;
    public ju5 M;
    public String N;
    public final int O;
    public final boolean P;
    public eb9 Q;
    public final boolean R;
    public String S;
    public final Location T;
    public int U;
    public int V;
    public ob6 W;
    public gj5 X;
    public fj5 a;
    public eg9 b;
    public qj1 c;
    public vc0 d;
    public n91 e;
    public oj1 f;
    public AnimatorSet h;
    public pj1 n;
    public final ad0 r;
    public FrameLayout s;
    public fva w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public hj5(Bundle bundle) {
        super(bundle);
        this.O = bundle.getInt("chatType", 0);
        this.r = new ad0((ayb) null);
        this.S = bundle.getString("address");
        this.T = (Location) bundle.getParcelable("location");
        this.R = bundle.getBoolean("forImport", false);
        this.N = bundle.getString("title", null);
        this.P = bundle.getBoolean("canToggleTopics", true);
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
        bm.f3(new nj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.B6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.h6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj5.createView(android.content.Context):android.view.View");
    }

    public final String d0(int i) {
        return getMessagesController().X1((Long) this.J.get(i)).first_name;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = mj7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof kj5) {
                            ((kj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == sv7.U) {
            this.U = 0;
            this.L = false;
            fva fvaVar = this.w;
            if (fvaVar != null) {
                fvaVar.b(false);
            }
            qj1 qj1Var = this.c;
            if (qj1Var != null) {
                qj1Var.setEnabled(true);
            }
        } else if (i == sv7.T) {
            this.U = 0;
            long longValue = ((Long) objArr[0]).longValue();
            gj5 gj5Var = this.X;
            if (gj5Var != null) {
                gj5Var.a(this, longValue);
            } else {
                sv7.f(this.currentAccount).k(sv7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new gw1(bundle), true);
            }
            if (this.E != null || this.F != null || this.G != null) {
                getMessagesController().z(longValue, null, this.E, this.F, this.G, this.I, this.H, this.x, this.y, null);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.M.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.M.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(am7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    public final void f0(boolean z, boolean z2) {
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
            this.h.addListener(new gj4((byte) 6, this, z));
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
    public final zl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f7));
        arrayList.add(new izb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.g7));
        arrayList.add(new izb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.h7));
        arrayList.add(new izb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Gi));
        arrayList.add(new izb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Hi));
        arrayList.add(new izb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.e6));
        arrayList.add(new izb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f6));
        arrayList.add(new izb(this.b, 4, new Class[]{kj5.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, eyb.Ji));
        return arrayList;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.M.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qj1 qj1Var = this.c;
        if (qj1Var != null && qj1Var.e) {
            if (z) {
                qj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        hj5 hj5Var;
        sv7.f(this.currentAccount).b(this, 2);
        sv7.f(this.currentAccount).b(this, sv7.T);
        sv7.f(this.currentAccount).b(this, sv7.U);
        ju5 ju5Var = new ju5(2, true, true);
        this.M = ju5Var;
        ju5Var.a = this;
        ju5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.J = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = eaf.c(i, 1, longArray[i], this.J);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.J.size(); i2++) {
            Long l = (Long) this.J.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            hj5Var = this;
            am7.a0(this.currentAccount).a.b(new hb5(hj5Var, arrayList2, arrayList, countDownLatch, (byte) 5));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                cg4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                hj5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        } else {
            hj5Var = this;
        }
        hj5Var.V = hj5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.f(this.currentAccount).n(this, 2);
        sv7.f(this.currentAccount).n(this, sv7.T);
        sv7.f(this.currentAccount).n(this, sv7.U);
        this.M.c();
        if (this.U != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.U, true);
        }
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.q();
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.u();
        }
        this.M.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.M.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.v();
        }
        fj5 fj5Var = this.a;
        if (fj5Var != null) {
            fj5Var.f();
        }
        this.M.k();
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            eg9 eg9Var = this.b;
            if (eg9Var != null) {
                eg9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            qj1 qj1Var = this.c;
            if (qj1Var != null && qj1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(eyb.A6));
                this.c.getEditText().v(getThemedColor(eyb.e6), getThemedColor(eyb.f6), getThemedColor(eyb.j7));
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            qj1 qj1Var = this.c;
            fx3 fx3Var = qj1Var.a;
            fx3Var.requestFocus();
            lx3 lx3Var = qj1Var.Q;
            if (lx3Var != null) {
                ((b32) ((ckd) lx3Var).a).w(fx3Var);
            } else {
                bm.H3(fx3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        ju5 ju5Var = this.M;
        if (ju5Var != null) {
            ju5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            qj1 qj1Var = this.c;
            if (qj1Var != null) {
                qj1Var.setText(string);
            } else {
                this.N = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ju5 ju5Var = this.M;
        if (ju5Var != null && (str = ju5Var.f) != null) {
            bundle.putString("path", str);
        }
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            String obj = qj1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }
}

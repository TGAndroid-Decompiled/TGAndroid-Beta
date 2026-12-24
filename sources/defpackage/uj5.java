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
public final class uj5 extends e implements tw7, uu5 {
    public TLRPC.InputFile E;
    public TLRPC.InputFile F;
    public TLRPC.VideoSize G;
    public String H;
    public double I;
    public ArrayList J;
    public boolean K;
    public boolean L;
    public vu5 M;
    public String N;
    public final int O;
    public final boolean P;
    public cd9 Q;
    public final boolean R;
    public String S;
    public final Location T;
    public int U;
    public int V;
    public cc6 W;
    public tj5 X;
    public sj5 a;
    public bi9 b;
    public nj1 c;
    public vc0 d;
    public k91 e;
    public lj1 f;
    public AnimatorSet h;
    public mj1 n;
    public final ad0 r;
    public FrameLayout s;
    public gxa w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public uj5(Bundle bundle) {
        super(bundle);
        this.O = bundle.getInt("chatType", 0);
        this.r = new ad0((k0c) null);
        this.S = bundle.getString("address");
        this.T = (Location) bundle.getParcelable("location");
        this.R = bundle.getBoolean("forImport", false);
        this.N = bundle.getString("title", null);
        this.P = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void I(float f) {
        mj1 mj1Var = this.n;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        mj1 mj1Var = this.n;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.B6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final String c0(int i) {
        return getMessagesController().Z1((Long) this.J.get(i)).first_name;
    }

    @Override
    public final android.view.View createView(android.content.Context r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(en7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = pk7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof xj5) {
                            ((xj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == xw7.U) {
            this.U = 0;
            this.L = false;
            gxa gxaVar = this.w;
            if (gxaVar != null) {
                gxaVar.b(false);
            }
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                nj1Var.setEnabled(true);
            }
        } else if (i == xw7.T) {
            this.U = 0;
            long longValue = ((Long) objArr[0]).longValue();
            tj5 tj5Var = this.X;
            if (tj5Var != null) {
                tj5Var.a(this, longValue);
            } else {
                xw7.f(this.currentAccount).k(xw7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zv1(bundle), true);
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
                lj1 lj1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(lj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                lj1 lj1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(lj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new xk4((byte) 5, this, z));
            this.h.start();
            return;
        }
        lj1 lj1Var3 = this.f;
        if (z) {
            lj1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        lj1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Gi));
        arrayList.add(new t1c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hi));
        arrayList.add(new t1c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
        arrayList.add(new t1c(this.b, 4, new Class[]{xj5.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.Ji));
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
        nj1 nj1Var = this.c;
        if (nj1Var != null && nj1Var.e) {
            if (z) {
                nj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        uj5 uj5Var;
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.T);
        xw7.f(this.currentAccount).b(this, xw7.U);
        vu5 vu5Var = new vu5(2, true, true);
        this.M = vu5Var;
        vu5Var.a = this;
        vu5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.J = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = pdf.c(i, 1, longArray[i], this.J);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.J.size(); i2++) {
            Long l = (Long) this.J.get(i2);
            if (getMessagesController().Z1(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            uj5Var = this;
            en7.a0(this.currentAccount).a.b(new hd5(uj5Var, arrayList2, arrayList, countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                uj5Var.getMessagesController().l4((TLRPC.User) obj, true, false);
            }
        } else {
            uj5Var = this;
        }
        uj5Var.V = uj5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.T);
        xw7.f(this.currentAccount).n(this, xw7.U);
        this.M.c();
        if (this.U != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.U, true);
        }
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.q();
        }
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.u();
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
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.v();
        }
        sj5 sj5Var = this.a;
        if (sj5Var != null) {
            sj5Var.f();
        }
        this.M.k();
        bm.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            bi9 bi9Var = this.b;
            if (bi9Var != null) {
                bi9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            nj1 nj1Var = this.c;
            if (nj1Var != null && nj1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(p0c.A6));
                this.c.getEditText().v(getThemedColor(p0c.e6), getThemedColor(p0c.f6), getThemedColor(p0c.j7));
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            nj1 nj1Var = this.c;
            hx3 hx3Var = nj1Var.a;
            hx3Var.requestFocus();
            mx3 mx3Var = nj1Var.Q;
            if (mx3Var != null) {
                ((u22) ((mnd) mx3Var).b).v(hx3Var);
            } else {
                bm.I3(hx3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        vu5 vu5Var = this.M;
        if (vu5Var != null) {
            vu5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                nj1Var.setText(string);
            } else {
                this.N = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        vu5 vu5Var = this.M;
        if (vu5Var != null && (str = vu5Var.f) != null) {
            bundle.putString("path", str);
        }
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            String obj = nj1Var.getText().toString();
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
    public final boolean x() {
        return false;
    }

    @Override
    public final void T() {
    }
}

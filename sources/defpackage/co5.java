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
public final class co5 extends e implements r18, ez5 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public fz5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public bi9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public ug6 Z;
    public ao5 a;
    public bo5 a0;
    public bn9 b;
    public kk1 c;
    public gd0 d;
    public ea1 e;
    public ik1 f;
    public AnimatorSet h;
    public jk1 n;
    public final ld0 r;
    public FrameLayout s;
    public c3b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public co5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new ld0((f6c) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void M(float f) {
        jk1 jk1Var = this.n;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        jk1 jk1Var = this.n;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final android.view.View createView(android.content.Context r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ep7.z5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof fo5) {
                            ((fo5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == v18.U) {
            this.X = 0;
            this.O = false;
            c3b c3bVar = this.w;
            if (c3bVar != null) {
                c3bVar.b(false);
            }
            kk1 kk1Var = this.c;
            if (kk1Var != null) {
                kk1Var.setEnabled(true);
            }
        } else if (i == v18.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            bo5 bo5Var = this.a0;
            if (bo5Var != null) {
                bo5Var.a(this, longValue);
            } else {
                v18.f(this.currentAccount).k(v18.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zw1(bundle), true);
            }
            if (this.H != null || this.I != null || this.J != null) {
                getMessagesController().z(longValue, null, this.H, this.I, this.J, this.L, this.K, this.x, this.y, null);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.P.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.P.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gi));
        arrayList.add(new o7c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hi));
        arrayList.add(new o7c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
        arrayList.add(new o7c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f6));
        arrayList.add(new o7c(this.b, 4, new Class[]{fo5.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.Ji));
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

    public final String j0(int i) {
        return getMessagesController().X1((Long) this.M.get(i)).first_name;
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(sr7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    public final void l0(boolean z, boolean z2) {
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
                ik1 ik1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ik1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                ik1 ik1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ik1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new ro4((byte) 5, this, z));
            this.h.start();
            return;
        }
        ik1 ik1Var3 = this.f;
        if (z) {
            ik1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        ik1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        kk1 kk1Var = this.c;
        if (kk1Var != null && kk1Var.e) {
            if (z) {
                kk1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        co5 co5Var;
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.T);
        v18.f(this.currentAccount).b(this, v18.U);
        fz5 fz5Var = new fz5(2, true, true);
        this.P = fz5Var;
        fz5Var.a = this;
        fz5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = mke.f(i, 1, longArray[i], this.M);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            Long l = (Long) this.M.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            co5Var = this;
            sr7.a0(this.currentAccount).a.b(new yf5(co5Var, arrayList2, arrayList, countDownLatch, (byte) 5));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                co5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        } else {
            co5Var = this;
        }
        co5Var.Y = co5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.T);
        v18.f(this.currentAccount).n(this, v18.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.q();
        }
        cm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.u();
        }
        this.P.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.P.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.v();
        }
        ao5 ao5Var = this.a;
        if (ao5Var != null) {
            ao5Var.f();
        }
        this.P.k();
        cm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            bn9 bn9Var = this.b;
            if (bn9Var != null) {
                bn9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            kk1 kk1Var = this.c;
            if (kk1Var != null && kk1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(j6c.A6));
                this.c.getEditText().v(getThemedColor(j6c.e6), getThemedColor(j6c.f6), getThemedColor(j6c.j7));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            kk1 kk1Var = this.c;
            sz3 sz3Var = kk1Var.a;
            sz3Var.requestFocus();
            xz3 xz3Var = kk1Var.T;
            if (xz3Var != null) {
                ((d42) ((sud) xz3Var).b).v(sz3Var);
            } else {
                cm.H3(sz3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        fz5 fz5Var = this.P;
        if (fz5Var != null) {
            fz5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            kk1 kk1Var = this.c;
            if (kk1Var != null) {
                kk1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        fz5 fz5Var = this.P;
        if (fz5Var != null && (str = fz5Var.f) != null) {
            bundle.putString("path", str);
        }
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            String obj = kk1Var.getText().toString();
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
    public final void a0() {
    }
}

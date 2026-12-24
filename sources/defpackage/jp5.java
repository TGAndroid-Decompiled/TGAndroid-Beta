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
public final class jp5 extends e implements f38, l06 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public m06 P;
    public String Q;
    public final int R;
    public final boolean S;
    public vj9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public di6 Z;
    public hp5 a;
    public ip5 a0;
    public uo9 b;
    public jl1 c;
    public ge0 d;
    public eb1 e;
    public hl1 f;
    public AnimatorSet h;
    public il1 n;
    public final le0 r;
    public FrameLayout s;
    public y4b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public jp5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new le0((h8c) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void M(float f) {
        il1 il1Var = this.n;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        il1 il1Var = this.n;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.B6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.h6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final android.view.View createView(android.content.Context r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = pq7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof mp5) {
                            ((mp5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == j38.U) {
            this.X = 0;
            this.O = false;
            y4b y4bVar = this.w;
            if (y4bVar != null) {
                y4bVar.b(false);
            }
            jl1 jl1Var = this.c;
            if (jl1Var != null) {
                jl1Var.setEnabled(true);
            }
        } else if (i == j38.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ip5 ip5Var = this.a0;
            if (ip5Var != null) {
                ip5Var.a(this, longValue);
            } else {
                j38.f(this.currentAccount).k(j38.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new yx1(bundle), true);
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
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Gi));
        arrayList.add(new p9c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hi));
        arrayList.add(new p9c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
        arrayList.add(new p9c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
        arrayList.add(new p9c(this.b, 4, new Class[]{mp5.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.Ji));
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
        return getMessagesController().a2((Long) this.M.get(i)).first_name;
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(et7.a0(this.currentAccount).k0(arrayList2));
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
                hl1 hl1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(hl1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                hl1 hl1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(hl1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new yp4((byte) 5, this, z));
            this.h.start();
            return;
        }
        hl1 hl1Var3 = this.f;
        if (z) {
            hl1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        hl1Var3.setAlpha(1.0f);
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
        jl1 jl1Var = this.c;
        if (jl1Var != null && jl1Var.e) {
            if (z) {
                jl1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        jp5 jp5Var;
        j38.f(this.currentAccount).b(this, 2);
        j38.f(this.currentAccount).b(this, j38.T);
        j38.f(this.currentAccount).b(this, j38.U);
        m06 m06Var = new m06(2, true, true);
        this.P = m06Var;
        m06Var.a = this;
        m06Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = ide.f(i, 1, longArray[i], this.M);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            Long l = (Long) this.M.get(i2);
            if (getMessagesController().a2(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            jp5Var = this;
            et7.a0(this.currentAccount).a.b(new xi5(jp5Var, arrayList2, arrayList, countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                jp5Var.getMessagesController().n4((TLRPC.User) obj, true, false);
            }
        } else {
            jp5Var = this;
        }
        jp5Var.Y = jp5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, 2);
        j38.f(this.currentAccount).n(this, j38.T);
        j38.f(this.currentAccount).n(this, j38.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.q();
        }
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.u();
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
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.v();
        }
        hp5 hp5Var = this.a;
        if (hp5Var != null) {
            hp5Var.f();
        }
        this.P.k();
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            uo9 uo9Var = this.b;
            if (uo9Var != null) {
                uo9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            jl1 jl1Var = this.c;
            if (jl1Var != null && jl1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(l8c.A6));
                this.c.getEditText().v(getThemedColor(l8c.e6), getThemedColor(l8c.f6), getThemedColor(l8c.j7));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            jl1 jl1Var = this.c;
            a14 a14Var = jl1Var.a;
            a14Var.requestFocus();
            f14 f14Var = jl1Var.T;
            if (f14Var != null) {
                ((a52) ((fxd) f14Var).b).v(a14Var);
            } else {
                cn.I3(a14Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        m06 m06Var = this.P;
        if (m06Var != null) {
            m06Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            jl1 jl1Var = this.c;
            if (jl1Var != null) {
                jl1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        m06 m06Var = this.P;
        if (m06Var != null && (str = m06Var.f) != null) {
            bundle.putString("path", str);
        }
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            String obj = jl1Var.getText().toString();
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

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
public final class pj5 extends e implements ax7, pu5 {
    public g6c H;
    public g6c I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public qu5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public ic9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public xb6 Z;
    public zi1 a;
    public oj5 a0;
    public ch9 b;
    public tj1 c;
    public od0 d;
    public u91 e;
    public rj1 f;
    public AnimatorSet h;
    public sj1 n;
    public final sd0 r;
    public FrameLayout s;
    public jva w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public pj5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new sd0((ule) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void N(float f) {
        sj1 sj1Var = this.n;
        if (sj1Var == null) {
            return;
        }
        sj1Var.setProgress(f);
    }

    @Override
    public final void W(boolean z, boolean z2) {
        sj1 sj1Var = this.n;
        if (sj1Var == null) {
            return;
        }
        sj1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = mk7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof sj5) {
                            ((sj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ex7.U) {
            this.X = 0;
            this.O = false;
            jva jvaVar = this.w;
            if (jvaVar != null) {
                jvaVar.b(false);
            }
            tj1 tj1Var = this.c;
            if (tj1Var != null) {
                tj1Var.setEnabled(true);
            }
        } else if (i == ex7.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            oj5 oj5Var = this.a0;
            if (oj5Var != null) {
                oj5Var.d(this, longValue);
            } else {
                ex7.f(this.currentAccount).k(ex7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new yv1(bundle), true);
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
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Gi));
        arrayList.add(new cne(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Hi));
        arrayList.add(new cne(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
        arrayList.add(new cne(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
        arrayList.add(new cne(this.b, 4, new Class[]{sj5.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.Ji));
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

    public final String k0(int i) {
        return getMessagesController().b2((Long) this.M.get(i)).first_name;
    }

    public final void l0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(cn7.c0(this.currentAccount).m0(arrayList2));
        countDownLatch.countDown();
    }

    public final void m0(boolean z, boolean z2) {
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
                rj1 rj1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(rj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                rj1 rj1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(rj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new wl4(this, z, (byte) 5));
            this.h.start();
            return;
        }
        rj1 rj1Var3 = this.f;
        if (z) {
            rj1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        rj1Var3.setAlpha(1.0f);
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
        tj1 tj1Var = this.c;
        if (tj1Var != null && tj1Var.e) {
            if (z) {
                tj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        pj5 pj5Var;
        ex7.f(this.currentAccount).b(this, 2);
        ex7.f(this.currentAccount).b(this, ex7.T);
        ex7.f(this.currentAccount).b(this, ex7.U);
        qu5 qu5Var = new qu5(2, true, true);
        this.P = qu5Var;
        qu5Var.a = this;
        qu5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = zkg.f(i, 1, longArray[i], this.M);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            Long l = (Long) this.M.get(i2);
            if (getMessagesController().b2(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            pj5Var = this;
            cn7.c0(this.currentAccount).a.b(new me5(pj5Var, arrayList2, arrayList, countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                pj5Var.getMessagesController().n4((k2d) obj, true, false);
            }
        } else {
            pj5Var = this;
        }
        pj5Var.Y = pj5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, 2);
        ex7.f(this.currentAccount).n(this, ex7.T);
        ex7.f(this.currentAccount).n(this, ex7.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.q();
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.u();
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
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.v();
        }
        zi1 zi1Var = this.a;
        if (zi1Var != null) {
            zi1Var.f();
        }
        this.P.k();
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            ch9 ch9Var = this.b;
            if (ch9Var != null) {
                ch9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            tj1 tj1Var = this.c;
            if (tj1Var != null && tj1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(yle.A6));
                this.c.getEditText().v(getThemedColor(yle.e6), getThemedColor(yle.f6), getThemedColor(yle.j7));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            tj1 tj1Var = this.c;
            ux3 ux3Var = tj1Var.a;
            ux3Var.requestFocus();
            zx3 zx3Var = tj1Var.T;
            if (zx3Var != null) {
                ((w22) ((kq6) zx3Var).b).v(ux3Var);
            } else {
                nm.J3(ux3Var);
            }
        }
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, g6cVar, g6cVar2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        qu5 qu5Var = this.P;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            tj1 tj1Var = this.c;
            if (tj1Var != null) {
                tj1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        qu5 qu5Var = this.P;
        if (qu5Var != null && (str = qu5Var.f) != null) {
            bundle.putString("path", str);
        }
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            String obj = tj1Var.getText().toString();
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
    public final void c0() {
    }
}

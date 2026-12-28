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
public final class nj5 extends e implements uv7, nu5 {
    public p3c H;
    public p3c I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public ou5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public pa9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public tb6 Z;
    public yi1 a;
    public mj5 a0;
    public kf9 b;
    public sj1 c;
    public od0 d;
    public t91 e;
    public qj1 f;
    public AnimatorSet h;
    public rj1 n;
    public final sd0 r;
    public FrameLayout s;
    public pta w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public nj5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new sd0((wie) null);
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
        rj1 rj1Var = this.n;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(f);
    }

    @Override
    public final void V(boolean z, boolean z2) {
        rj1 rj1Var = this.n;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.B6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.h6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj5.createView(android.content.Context):android.view.View");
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
                int i3 = gj7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof qj5) {
                            ((qj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == yv7.U) {
            this.X = 0;
            this.O = false;
            pta ptaVar = this.w;
            if (ptaVar != null) {
                ptaVar.b(false);
            }
            sj1 sj1Var = this.c;
            if (sj1Var != null) {
                sj1Var.setEnabled(true);
            }
        } else if (i == yv7.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            mj5 mj5Var = this.a0;
            if (mj5Var != null) {
                mj5Var.d(this, longValue);
            } else {
                yv7.f(this.currentAccount).k(yv7.s, new Object[0]);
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
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gi));
        arrayList.add(new eke(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Hi));
        arrayList.add(new eke(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
        arrayList.add(new eke(this.b, 4, new Class[]{qj5.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.Ji));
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
        arrayList.addAll(xl7.b0(this.currentAccount).l0(arrayList2));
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
                qj1 qj1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(qj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                qj1 qj1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(qj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new vl4(this, z, (byte) 5));
            this.h.start();
            return;
        }
        qj1 qj1Var3 = this.f;
        if (z) {
            qj1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        qj1Var3.setAlpha(1.0f);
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
        sj1 sj1Var = this.c;
        if (sj1Var != null && sj1Var.e) {
            if (z) {
                sj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        nj5 nj5Var;
        yv7.f(this.currentAccount).b(this, 2);
        yv7.f(this.currentAccount).b(this, yv7.T);
        yv7.f(this.currentAccount).b(this, yv7.U);
        ou5 ou5Var = new ou5(2, true, true);
        this.P = ou5Var;
        ou5Var.a = this;
        ou5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = fhg.f(i, 1, longArray[i], this.M);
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
            nj5Var = this;
            xl7.b0(this.currentAccount).a.b(new ke5(nj5Var, arrayList2, arrayList, countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                nj5Var.getMessagesController().p4((qzc) obj, true, false);
            }
        } else {
            nj5Var = this;
        }
        nj5Var.Y = nj5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, 2);
        yv7.f(this.currentAccount).n(this, yv7.T);
        yv7.f(this.currentAccount).n(this, yv7.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.q();
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.u();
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
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.v();
        }
        yi1 yi1Var = this.a;
        if (yi1Var != null) {
            yi1Var.f();
        }
        this.P.k();
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            kf9 kf9Var = this.b;
            if (kf9Var != null) {
                kf9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            sj1 sj1Var = this.c;
            if (sj1Var != null && sj1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(aje.A6));
                this.c.getEditText().v(getThemedColor(aje.e6), getThemedColor(aje.f6), getThemedColor(aje.j7));
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            sj1 sj1Var = this.c;
            tx3 tx3Var = sj1Var.a;
            tx3Var.requestFocus();
            yx3 yx3Var = sj1Var.T;
            if (yx3Var != null) {
                ((v22) ((pp6) yx3Var).b).v(tx3Var);
            } else {
                nm.J3(tx3Var);
            }
        }
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, p3cVar, p3cVar2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        ou5 ou5Var = this.P;
        if (ou5Var != null) {
            ou5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            sj1 sj1Var = this.c;
            if (sj1Var != null) {
                sj1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ou5 ou5Var = this.P;
        if (ou5Var != null && (str = ou5Var.f) != null) {
            bundle.putString("path", str);
        }
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            String obj = sj1Var.getText().toString();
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

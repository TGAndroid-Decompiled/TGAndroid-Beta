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
public final class ej5 extends e implements kv7, fu5 {
    public TLRPC.InputFile E;
    public TLRPC.InputFile F;
    public TLRPC.VideoSize G;
    public String H;
    public double I;
    public ArrayList J;
    public boolean K;
    public boolean L;
    public gu5 M;
    public String N;
    public final int O;
    public final boolean P;
    public ab9 Q;
    public final boolean R;
    public String S;
    public final Location T;
    public int U;
    public int V;
    public lb6 W;
    public dj5 X;
    public cj5 a;
    public ag9 b;
    public qj1 c;
    public vc0 d;
    public n91 e;
    public oj1 f;
    public AnimatorSet h;
    public pj1 n;
    public final ad0 r;
    public FrameLayout s;
    public bva w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public ej5(Bundle bundle) {
        super(bundle);
        this.O = bundle.getInt("chatType", 0);
        this.r = new ad0((rxb) null);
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
        hashSet.add(Integer.valueOf(vxb.B6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.h6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej5.createView(android.content.Context):android.view.View");
    }

    public final String d0(int i) {
        return getMessagesController().X1((Long) this.J.get(i)).first_name;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ij7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof hj5) {
                            ((hj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ov7.U) {
            this.U = 0;
            this.L = false;
            bva bvaVar = this.w;
            if (bvaVar != null) {
                bvaVar.b(false);
            }
            qj1 qj1Var = this.c;
            if (qj1Var != null) {
                qj1Var.setEnabled(true);
            }
        } else if (i == ov7.T) {
            this.U = 0;
            long longValue = ((Long) objArr[0]).longValue();
            dj5 dj5Var = this.X;
            if (dj5Var != null) {
                dj5Var.a(this, longValue);
            } else {
                ov7.f(this.currentAccount).k(ov7.s, new Object[0]);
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
        arrayList.addAll(wl7.a0(this.currentAccount).k0(arrayList2));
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
            this.h.addListener(new dj4((byte) 6, this, z));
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
    public final vl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f7));
        arrayList.add(new zyb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.g7));
        arrayList.add(new zyb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.h7));
        arrayList.add(new zyb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Gi));
        arrayList.add(new zyb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Hi));
        arrayList.add(new zyb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.e6));
        arrayList.add(new zyb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f6));
        arrayList.add(new zyb(this.b, 4, new Class[]{hj5.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.Ji));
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
        ej5 ej5Var;
        ov7.f(this.currentAccount).b(this, 2);
        ov7.f(this.currentAccount).b(this, ov7.T);
        ov7.f(this.currentAccount).b(this, ov7.U);
        gu5 gu5Var = new gu5(2, true, true);
        this.M = gu5Var;
        gu5Var.a = this;
        gu5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.J = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = s9f.c(i, 1, longArray[i], this.J);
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
            ej5Var = this;
            wl7.a0(this.currentAccount).a.b(new eb5(ej5Var, arrayList2, arrayList, countDownLatch, (byte) 5));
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
                ej5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        } else {
            ej5Var = this;
        }
        ej5Var.V = ej5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, 2);
        ov7.f(this.currentAccount).n(this, ov7.T);
        ov7.f(this.currentAccount).n(this, ov7.U);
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
        cj5 cj5Var = this.a;
        if (cj5Var != null) {
            cj5Var.f();
        }
        this.M.k();
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            ag9 ag9Var = this.b;
            if (ag9Var != null) {
                ag9Var.E1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            qj1 qj1Var = this.c;
            if (qj1Var != null && qj1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(vxb.A6));
                this.c.getEditText().v(getThemedColor(vxb.e6), getThemedColor(vxb.f6), getThemedColor(vxb.j7));
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            qj1 qj1Var = this.c;
            cx3 cx3Var = qj1Var.a;
            cx3Var.requestFocus();
            ix3 ix3Var = qj1Var.Q;
            if (ix3Var != null) {
                ((b32) ((rjd) ix3Var).a).v(cx3Var);
            } else {
                bm.H3(cx3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        gu5 gu5Var = this.M;
        if (gu5Var != null) {
            gu5Var.f = bundle.getString("path");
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
        gu5 gu5Var = this.M;
        if (gu5Var != null && (str = gu5Var.f) != null) {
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

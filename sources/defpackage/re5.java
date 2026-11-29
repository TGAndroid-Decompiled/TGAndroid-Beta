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
public final class re5 extends e implements kp7, tp5 {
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
    public up5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public q49 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public we4 Y;
    public qe5 Z;
    public pe5 a;
    public u99 b;
    public qv3 c;
    public mc0 d;
    public b91 e;
    public dj1 f;
    public AnimatorSet h;
    public ej1 n;
    public final rc0 r;
    public FrameLayout s;
    public br4 w;
    public m8 x;
    public Drawable y;

    public re5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new rc0((wqb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void H(float f) {
        ej1 ej1Var = this.n;
        if (ej1Var == null) {
            return;
        }
        ej1Var.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        ej1 ej1Var = this.n;
        if (ej1Var == null) {
            return;
        }
        ej1Var.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.H6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.n6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().Y1((Long) this.L.get(i)).first_name;
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re5.createView(android.content.Context):android.view.View");
    }

    public final void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(nh7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ye7.t5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof ue5) {
                            ((ue5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == op7.S) {
            this.W = 0;
            this.N = false;
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.f(false, true);
            }
            qv3 qv3Var = this.c;
            if (qv3Var != null) {
                qv3Var.setEnabled(true);
            }
        } else if (i == op7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            qe5 qe5Var = this.Z;
            if (qe5Var != null) {
                qe5Var.a(this, longValue);
            } else {
                op7.f(this.currentAccount).k(op7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zv1(bundle), true);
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
                dj1 dj1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(dj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                dj1 dj1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(dj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new kg4((byte) 6, this, z));
            this.h.start();
            return;
        }
        dj1 dj1Var3 = this.f;
        if (z) {
            dj1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        dj1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l7));
        arrayList.add(new csb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.m7));
        arrayList.add(new csb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.n7));
        arrayList.add(new csb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Oi));
        arrayList.add(new csb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Pi));
        arrayList.add(new csb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
        arrayList.add(new csb(this.b, 4, new Class[]{ue5.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.Ri));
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
        qv3 qv3Var = this.c;
        if (qv3Var != null && qv3Var.e) {
            if (z) {
                qv3Var.k(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        re5 re5Var;
        op7.f(this.currentAccount).b(this, 2);
        op7.f(this.currentAccount).b(this, op7.R);
        op7.f(this.currentAccount).b(this, op7.S);
        up5 up5Var = new up5(2, true, true);
        this.O = up5Var;
        up5Var.a = this;
        up5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = m2f.c(i, 1, longArray[i], this.L);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.L.size(); i2++) {
            Long l = (Long) this.L.get(i2);
            if (getMessagesController().Y1(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            re5Var = this;
            nh7.a0(this.currentAccount).a.c(new y75(re5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                re5Var.getMessagesController().j4((TLRPC.User) obj, true, false);
            }
        } else {
            re5Var = this;
        }
        re5Var.X = re5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, 2);
        op7.f(this.currentAccount).n(this, op7.R);
        op7.f(this.currentAccount).n(this, op7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            qv3Var.o();
        }
        hm.y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            qv3Var.r();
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
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            qv3Var.s();
        }
        pe5 pe5Var = this.a;
        if (pe5Var != null) {
            pe5Var.f();
        }
        this.O.k();
        hm.V2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.updateColors();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            u99 u99Var = this.b;
            if (u99Var != null) {
                u99Var.z1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            qv3 qv3Var = this.c;
            if (qv3Var != null && qv3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(brb.G6));
                this.c.getEditText().u(getThemedColor(brb.k6), getThemedColor(brb.l6), getThemedColor(brb.p7));
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            lv3 lv3Var = this.c.a;
            lv3Var.requestFocus();
            hm.E3(lv3Var);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        up5 up5Var = this.O;
        if (up5Var != null) {
            up5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            qv3 qv3Var = this.c;
            if (qv3Var != null) {
                qv3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        up5 up5Var = this.O;
        if (up5Var != null && (str = up5Var.f) != null) {
            bundle.putString("path", str);
        }
        qv3 qv3Var = this.c;
        if (qv3Var != null) {
            String obj = qv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void T() {
    }
}

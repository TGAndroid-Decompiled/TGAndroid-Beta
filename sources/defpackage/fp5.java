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
public final class fp5 extends e implements r28, h06 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public i06 P;
    public String Q;
    public final int R;
    public final boolean S;
    public vi9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public bi6 Z;
    public dp5 a;
    public ep5 a0;
    public un9 b;
    public hl1 c;
    public ge0 d;
    public cb1 e;
    public fl1 f;
    public AnimatorSet h;
    public gl1 n;
    public final le0 r;
    public FrameLayout s;
    public y3b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public fp5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new le0((z6c) null);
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
        gl1 gl1Var = this.n;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        gl1 gl1Var = this.n;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.B6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final android.view.View createView(android.content.Context r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = cq7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof ip5) {
                            ((ip5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == v28.U) {
            this.X = 0;
            this.O = false;
            y3b y3bVar = this.w;
            if (y3bVar != null) {
                y3bVar.b(false);
            }
            hl1 hl1Var = this.c;
            if (hl1Var != null) {
                hl1Var.setEnabled(true);
            }
        } else if (i == v28.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ep5 ep5Var = this.a0;
            if (ep5Var != null) {
                ep5Var.a(this, longValue);
            } else {
                v28.f(this.currentAccount).k(v28.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new wx1(bundle), true);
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
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Gi));
        arrayList.add(new h8c(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hi));
        arrayList.add(new h8c(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
        arrayList.add(new h8c(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
        arrayList.add(new h8c(this.b, 4, new Class[]{ip5.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.Ji));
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
        return getMessagesController().b2((Long) this.M.get(i)).first_name;
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(qs7.a0(this.currentAccount).k0(arrayList2));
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
                fl1 fl1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(fl1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                fl1 fl1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fl1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new wp4((byte) 5, this, z));
            this.h.start();
            return;
        }
        fl1 fl1Var3 = this.f;
        if (z) {
            fl1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        fl1Var3.setAlpha(1.0f);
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
        hl1 hl1Var = this.c;
        if (hl1Var != null && hl1Var.e) {
            if (z) {
                hl1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        fp5 fp5Var;
        v28.f(this.currentAccount).b(this, 2);
        v28.f(this.currentAccount).b(this, v28.T);
        v28.f(this.currentAccount).b(this, v28.U);
        i06 i06Var = new i06(2, true, true);
        this.P = i06Var;
        i06Var.a = this;
        i06Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = u9e.f(i, 1, longArray[i], this.M);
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
            fp5Var = this;
            qs7.a0(this.currentAccount).a.b(new ti5(fp5Var, arrayList2, arrayList, countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                fp5Var.getMessagesController().o4((TLRPC.User) obj, true, false);
            }
        } else {
            fp5Var = this;
        }
        fp5Var.Y = fp5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, 2);
        v28.f(this.currentAccount).n(this, v28.T);
        v28.f(this.currentAccount).n(this, v28.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.q();
        }
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.u();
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
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.v();
        }
        dp5 dp5Var = this.a;
        if (dp5Var != null) {
            dp5Var.f();
        }
        this.P.k();
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            un9 un9Var = this.b;
            if (un9Var != null) {
                un9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            hl1 hl1Var = this.c;
            if (hl1Var != null && hl1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(d7c.A6));
                this.c.getEditText().v(getThemedColor(d7c.e6), getThemedColor(d7c.f6), getThemedColor(d7c.j7));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            hl1 hl1Var = this.c;
            y04 y04Var = hl1Var.a;
            y04Var.requestFocus();
            d14 d14Var = hl1Var.T;
            if (d14Var != null) {
                ((y42) ((wvd) d14Var).b).v(y04Var);
            } else {
                cn.I3(y04Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        i06 i06Var = this.P;
        if (i06Var != null) {
            i06Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            hl1 hl1Var = this.c;
            if (hl1Var != null) {
                hl1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        i06 i06Var = this.P;
        if (i06Var != null && (str = i06Var.f) != null) {
            bundle.putString("path", str);
        }
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            String obj = hl1Var.getText().toString();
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

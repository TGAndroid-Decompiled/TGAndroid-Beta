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
public final class qg5 extends e implements ss7, gr5 {
    public k1c H;
    public k1c I;
    public dbd J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public hr5 P;
    public String Q;
    public final int R;
    public final boolean S;
    public a79 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public l86 Z;
    public ji1 a;
    public pg5 a0;
    public rb9 b;
    public cj1 c;
    public jd0 d;
    public i91 e;
    public aj1 f;
    public AnimatorSet h;
    public bj1 n;
    public final nd0 r;
    public FrameLayout s;
    public soa w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public qg5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new nd0((wue) null);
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
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1(this, k1cVar, k1cVar2, dbdVar, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void M(float f) {
        bj1 bj1Var = this.n;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(f);
    }

    @Override
    public final void V(boolean z, boolean z2) {
        bj1 bj1Var = this.n;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = gg7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof tg5) {
                            ((tg5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ws7.U) {
            this.X = 0;
            this.O = false;
            soa soaVar = this.w;
            if (soaVar != null) {
                soaVar.b(false);
            }
            cj1 cj1Var = this.c;
            if (cj1Var != null) {
                cj1Var.setEnabled(true);
            }
        } else if (i == ws7.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            pg5 pg5Var = this.a0;
            if (pg5Var != null) {
                pg5Var.h(this, longValue);
            } else {
                ws7.f(this.currentAccount).k(ws7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new wu1(bundle), true);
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
    public final boolean e() {
        return true;
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gi));
        arrayList.add(new dwe(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hi));
        arrayList.add(new dwe(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
        arrayList.add(new dwe(this.b, 4, new Class[]{tg5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.Ji));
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
        arrayList.addAll(wi7.c0(this.currentAccount).m0(arrayList2));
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
                aj1 aj1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(aj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                aj1 aj1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(aj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new ij4(this, z, (byte) 5));
            this.h.start();
            return;
        }
        aj1 aj1Var3 = this.f;
        if (z) {
            aj1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        aj1Var3.setAlpha(1.0f);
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
        cj1 cj1Var = this.c;
        if (cj1Var != null && cj1Var.e) {
            if (z) {
                cj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        qg5 qg5Var;
        ws7.f(this.currentAccount).b(this, 2);
        ws7.f(this.currentAccount).b(this, ws7.T);
        ws7.f(this.currentAccount).b(this, ws7.U);
        hr5 hr5Var = new hr5(2, true, true);
        this.P = hr5Var;
        hr5Var.a = this;
        hr5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = emg.f(i, 1, longArray[i], this.M);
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
            qg5Var = this;
            wi7.c0(this.currentAccount).a.b(new tb5(qg5Var, arrayList2, arrayList, countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                qg5Var.getMessagesController().n4((s8d) obj, true, false);
            }
        } else {
            qg5Var = this;
        }
        qg5Var.Y = qg5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, 2);
        ws7.f(this.currentAccount).n(this, ws7.T);
        ws7.f(this.currentAccount).n(this, ws7.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.q();
        }
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.u();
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
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.v();
        }
        ji1 ji1Var = this.a;
        if (ji1Var != null) {
            ji1Var.f();
        }
        this.P.k();
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            rb9 rb9Var = this.b;
            if (rb9Var != null) {
                rb9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            cj1 cj1Var = this.c;
            if (cj1Var != null && cj1Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(ave.A6));
                this.c.getEditText().v(getThemedColor(ave.e6), getThemedColor(ave.f6), getThemedColor(ave.j7));
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            cj1 cj1Var = this.c;
            dw3 dw3Var = cj1Var.a;
            dw3Var.requestFocus();
            iw3 iw3Var = cj1Var.T;
            if (iw3Var != null) {
                ((s12) ((jt2) iw3Var).b).v(dw3Var);
            } else {
                pm.J3(dw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        hr5 hr5Var = this.P;
        if (hr5Var != null) {
            hr5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            cj1 cj1Var = this.c;
            if (cj1Var != null) {
                cj1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        hr5 hr5Var = this.P;
        if (hr5Var != null && (str = hr5Var.f) != null) {
            bundle.putString("path", str);
        }
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            String obj = cj1Var.getText().toString();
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
    public final void b0() {
    }
}

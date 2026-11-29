package defpackage;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class uec extends nz0 implements kp7 {
    public final byte S1;
    public final sk7 T1;
    public final rk7 U1;
    public final fi9 V1;
    public final qk7 W1;
    public final vh2 X1;
    public final ds0 Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashSet b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final HashMap f2;
    public final ArrayList g2;
    public final LinkedHashMap h2;
    public String i2;
    public f5a j2;
    public int k2;
    public final ArrayList l2;
    public boolean m2;
    public float n2;
    public bi2 o2;
    public final mpa p2;
    public int q2;
    public r75 r2;
    public final HashSet s2;
    public kfc t2;

    public uec(Activity activity, int i, e73 e73Var) {
        super(activity, null, true, false, e73Var);
        this.Z1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.a2 = arrayList;
        HashSet hashSet = new HashSet();
        this.b2 = hashSet;
        this.c2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.d2 = arrayList2;
        this.e2 = new ArrayList();
        this.f2 = new HashMap();
        this.g2 = new ArrayList();
        this.h2 = new LinkedHashMap();
        this.k2 = hm.L(120.0f);
        this.l2 = new ArrayList();
        this.m2 = false;
        this.p2 = new mpa(this, (byte) 10);
        this.q2 = -1;
        this.s2 = new HashSet();
        this.a = i;
        int i2 = brb.h5;
        L(i2);
        this.s = false;
        this.S1 = (byte) 4;
        f5a f5aVar = this.j2;
        if (f5aVar != null) {
            f5aVar.y = true;
        }
        qk7 qk7Var = new qk7(getContext(), e73Var, (byte) 1);
        this.W1 = qk7Var;
        qk7Var.setOnCloseClickListener(new oec(this, (byte) 10));
        qk7Var.setText(K0());
        qk7Var.setCloseImageVisible(false);
        qk7Var.f.c(false, 0.0f);
        this.o2 = new bi2(this, (byte) 4);
        rk7 rk7Var = new rk7(this, getContext(), e73Var, (byte) 1);
        this.U1 = rk7Var;
        asb.h(i2, e73Var, rk7Var);
        rk7Var.setOnSearchTextChange(new pec(this, (byte) 1));
        hashSet.isEmpty();
        rk7Var.b.r(nd6.M0(2131745532, null), false);
        fi9 fi9Var = new fi9((byte) 15, getContext(), this);
        this.V1 = fi9Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(qk7Var, 0, dve.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(rk7Var, dve.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(fi9Var, dve.f(1.0f, -1, 55, i5, 0, i5, 0));
        ds0 ds0Var = new ds0(getContext(), e73Var, (u99) null);
        this.Y1 = ds0Var;
        ds0Var.setClickable(true);
        ds0Var.setOrientation(1);
        ds0Var.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(10.0f));
        asb.h(i2, e73Var, ds0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(hm.L(12.0f), hm.L(4.0f), hm.L(12.0f), hm.L(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = brb.i6;
        hg0 Y = brb.Y(brb.v0(i6, this.J0), 6, 6);
        wrb M = asb.M(i6);
        linearLayout.setBackground(Y);
        asb.j(linearLayout, Y, null, M, e73Var);
        vh2 vh2Var = new vh2(24, e73Var, activity);
        this.X1 = vh2Var;
        vh2Var.b(brb.Fi, brb.j7, brb.k7);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(false, false);
        vh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        asb.X(textView, brb.j5, e73Var);
        ht2.r(14.0f, 1, 2131751758, textView, null);
        linearLayout.addView(textView, dve.t(-2, -2, 16, 9, 0, 0, 0));
        s1f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final uec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vh2 vh2Var2;
                byte b = r2;
                uec uecVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        uecVar.X1.a(!vh2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = uecVar.S1;
                        ArrayList arrayList3 = uecVar.l2;
                        HashSet hashSet2 = uecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : uecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hm.t1(uecVar.U1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        kfc kfcVar = uecVar.t2;
                                        if (kfcVar != null) {
                                            vh2 vh2Var3 = uecVar.X1;
                                            kfcVar.a(Boolean.valueOf((vh2Var3 == null || !vh2Var3.a.q) ? false : false), hashSet2);
                                            uecVar.t2 = null;
                                        }
                                        uecVar.dismiss();
                                        return;
                                    }
                                    List d = oo0.d(oo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (nec.b(j)) {
                                            b10.v(nd6.a0(null, null, 2131743365, fh3.s(j)), new d41(uecVar.c, uecVar.J0), 2131624012, 36);
                                            return;
                                        }
                                        rz4 rz4Var = new rz4(uecVar.getContext(), uecVar.a, j, d, new pec(uecVar, (byte) 0));
                                        rz4Var.b1(false);
                                        rz4Var.show();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ds0Var.addView(linearLayout, dve.t(-2, -2, 17, 0, 0, 0, 8));
        sk7 sk7Var = new sk7(this, getContext(), e73Var, (byte) 1);
        this.T1 = sk7Var;
        ds0Var.setAlpha(0.0f);
        ds0Var.setVisibility(8);
        sk7Var.setOnClickListener(new View.OnClickListener(this) {
            public final uec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vh2 vh2Var2;
                byte b = r2;
                uec uecVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        uecVar.X1.a(!vh2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = uecVar.S1;
                        ArrayList arrayList3 = uecVar.l2;
                        HashSet hashSet2 = uecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : uecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hm.t1(uecVar.U1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        kfc kfcVar = uecVar.t2;
                                        if (kfcVar != null) {
                                            vh2 vh2Var3 = uecVar.X1;
                                            kfcVar.a(Boolean.valueOf((vh2Var3 == null || !vh2Var3.a.q) ? false : false), hashSet2);
                                            uecVar.t2 = null;
                                        }
                                        uecVar.dismiss();
                                        return;
                                    }
                                    List d = oo0.d(oo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (nec.b(j)) {
                                            b10.v(nd6.a0(null, null, 2131743365, fh3.s(j)), new d41(uecVar.c, uecVar.J0), 2131624012, 36);
                                            return;
                                        }
                                        rz4 rz4Var = new rz4(uecVar.getContext(), uecVar.a, j, d, new pec(uecVar, (byte) 0));
                                        rz4Var.b1(false);
                                        rz4Var.show();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ds0Var.addView(sk7Var, dve.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.u0;
        viewGroup4.addView(ds0Var, dve.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.u0;
        viewGroup5.addView(frameLayout, dve.f(300.0f, -1, 87, i8, 0, i8, hm.L(68.0f)));
        f5a f5aVar2 = this.j2;
        u99 u99Var = this.n1;
        f5aVar2.n = arrayList;
        f5aVar2.f = u99Var;
        int i9 = this.u0;
        u99Var.setPadding(i9, 0, i9, hm.L(60.0f));
        this.n1.j(new c7b(this, (byte) 6));
        this.n1.setOnItemClickListener(new tec(this, e73Var, i));
        this.n1.setOnItemLongClickListener(new tec(this));
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.n1.setItemAnimator(hd3Var);
        this.n1.i(new ks(this, (byte) 10));
        rk7Var.setText("");
        rk7Var.d.b(false);
        rk7Var.b(false, hashSet, new oec(this, (byte) 11), null);
        qk7Var.setText(K0());
        jz0 jz0Var = this.o1;
        if (jz0Var != null) {
            jz0Var.setTitle(K0());
        }
        f1(false);
        d1(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(iu6.d0(this.a).j1);
        }
        h1(false, true);
    }

    @Override
    public final void H() {
        super.H();
        hm.r(this.p2);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        f5a f5aVar = new f5a(this.J0, getContext(), false);
        this.j2 = f5aVar;
        f5aVar.s = true;
        return f5aVar;
    }

    @Override
    public final CharSequence K0() {
        byte b = this.S1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return nd6.M0(2131749339, null);
                    }
                    return nd6.M0(2131743045, null);
                }
            } else {
                return nd6.M0(2131749346, null);
            }
        }
        return nd6.M0(2131749340, null);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        float max = Math.max(i, hm.m - hm.L(8.0f)) + hm.L(8.0f);
        qk7 qk7Var = this.W1;
        qk7Var.setTranslationY(max);
        float translationY = qk7Var.getTranslationY() + qk7Var.getMeasuredHeight();
        rk7 rk7Var = this.U1;
        rk7Var.setTranslationY(translationY);
        float translationY2 = rk7Var.getTranslationY() + rk7Var.getMeasuredHeight();
        fi9 fi9Var = this.V1;
        fi9Var.setTranslationY(translationY2);
        int measuredHeight = rk7Var.getMeasuredHeight() + qk7Var.getMeasuredHeight();
        this.n1.setTranslationY((fi9Var.getMeasuredHeight() + measuredHeight) - hm.L(8.0f));
    }

    public final void Z0() {
        byte b;
        if (this.b2.isEmpty() && (b = this.S1) != 1 && b != 2 && b != 4) {
            if (this.m2) {
                this.m2 = false;
                hm.d3(new oec(this, (byte) 4), 10L);
            }
        } else if (!this.m2) {
            this.m2 = true;
            hm.d3(new oec(this, (byte) 3), 10L);
        }
    }

    @Override
    public final void a0(Configuration configuration) {
        g1(false, true);
    }

    public final void a1() {
        if (!TextUtils.isEmpty(this.i2)) {
            this.i2 = null;
            this.U1.setText("");
            hm.r(this.p2);
            g1(true, true);
        }
    }

    public final e5a b1(e5a e5aVar) {
        TLRPC.User user = e5aVar.c;
        if (this.S1 == 4) {
            if (user == null) {
                return e5aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final uec b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    uec uecVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = uecVar.b2;
                            hashSet.add(Long.valueOf(j2));
                            kfc kfcVar = uecVar.t2;
                            if (kfcVar != null) {
                                kfcVar.a(Boolean.FALSE, hashSet);
                                uecVar.t2 = null;
                            }
                            uecVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = uecVar.b2;
                            hashSet2.add(Long.valueOf(j2));
                            kfc kfcVar2 = uecVar.t2;
                            if (kfcVar2 != null) {
                                kfcVar2.a(Boolean.TRUE, hashSet2);
                                uecVar.t2 = null;
                            }
                            uecVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final uec b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    uec uecVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = uecVar.b2;
                            hashSet.add(Long.valueOf(j2));
                            kfc kfcVar = uecVar.t2;
                            if (kfcVar != null) {
                                kfcVar.a(Boolean.FALSE, hashSet);
                                uecVar.t2 = null;
                            }
                            uecVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = uecVar.b2;
                            hashSet2.add(Long.valueOf(j2));
                            kfc kfcVar2 = uecVar.t2;
                            if (kfcVar2 != null) {
                                kfcVar2.a(Boolean.TRUE, hashSet2);
                                uecVar.t2 = null;
                            }
                            uecVar.dismiss();
                            return;
                    }
                }
            };
            e5aVar.n = r2;
            e5aVar.o = r3;
            return e5aVar;
        }
        e5aVar.m = new jmb(this, user, (byte) 10);
        return e5aVar;
    }

    public final int c1() {
        if (this.S1 == 4) {
            return Math.max(0, (ye7.t1(this.a).m4.E3.f() - this.s2.size()) - 1);
        }
        return 10;
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.c2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(rw2.r(this.a).f0);
            this.f2.putAll(rw2.r(this.a).h0);
            this.g2.addAll(rw2.r(this.a).i0);
            if (z) {
                g1(true, true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T2) {
            dismiss();
        } else if (i == op7.N) {
            hm.c3(new oec(this, (byte) 0));
        } else if (i == op7.S0) {
            hm.c3(new oec(this, (byte) 7));
        } else if (i == op7.E0) {
            hm.c3(new oec(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        hm.t1(this.U1.getEditText());
        super.dismiss();
    }

    public final void e1() {
        String M0;
        if (this.S1 == 4) {
            M0 = nd6.H(',', "UserSelectorLimit", c1());
        } else {
            M0 = nd6.M0(2131753233, null);
        }
        wqb wqbVar = this.J0;
        dy0 dy0Var = this.c;
        new d41(dy0Var, wqbVar).Q(2131623982, 36, M0).k(true);
        try {
            dy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void f1(boolean z) {
        sk7 sk7Var = this.T1;
        boolean z2 = false;
        sk7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.S1;
        HashSet hashSet = this.b2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) nd6.M0(2131752572, null));
        } else if (hashSet.size() == 0) {
            if (nd6.a0) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131749431, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) nd6.M0(2131749431, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) nd6.M0(2131749418, "GiftPremiumProceedBtn"));
        }
        sk7Var.c(hashSet.size(), true);
        sk7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        sk7Var.setEnabled(z2);
    }

    public final void g1(boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uec.g1(boolean, boolean):void");
    }

    public final void h1(boolean z, boolean z2) {
        int S;
        int S2;
        g1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            u99 u99Var = this.n1;
            if (i2 >= u99Var.getChildCount()) {
                break;
            }
            View childAt = u99Var.getChildAt(i2);
            if ((childAt instanceof w5a) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.a2;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    w5a w5aVar = (w5a) childAt;
                    w5aVar.c(((e5a) arrayList.get(S2)).j, z);
                    w5aVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.j2.l(0, i);
            f5a f5aVar = this.j2;
            f5aVar.l(i3, f5aVar.b() - i3);
        }
        f1(z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.T2);
        op7.f(this.a).b(this, op7.E0);
        op7.f(this.a).b(this, op7.N);
        op7.f(this.a).b(this, op7.S0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.T2);
        op7.f(this.a).n(this, op7.E0);
        op7.f(this.a).n(this, op7.N);
        op7.f(this.a).n(this, op7.S0);
    }

    @Override
    public final void q0() {
        super.q0();
        u99 u99Var = this.n1;
        if (u99Var != null) {
            for (int i = 0; i < u99Var.getChildCount(); i++) {
                try {
                    u99Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            }
        }
    }
}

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
public final class qfc extends oy0 implements hq7 {
    public final byte S1;
    public final zk7 T1;
    public final yk7 U1;
    public final eu8 V1;
    public final xk7 W1;
    public final yg2 X1;
    public final dr0 Y1;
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
    public f6a j2;
    public int k2;
    public final ArrayList l2;
    public boolean m2;
    public float n2;
    public dh2 o2;
    public final mqa p2;
    public int q2;
    public z75 r2;
    public final HashSet s2;
    public ggc t2;

    public qfc(Activity activity, int i, i63 i63Var) {
        super(activity, null, true, false, i63Var);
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
        this.k2 = hl.M(120.0f);
        this.l2 = new ArrayList();
        this.m2 = false;
        this.p2 = new mqa(this, (byte) 10);
        this.q2 = -1;
        this.s2 = new HashSet();
        this.a = i;
        int i2 = xrb.h5;
        L(i2);
        this.s = false;
        this.S1 = (byte) 4;
        f6a f6aVar = this.j2;
        if (f6aVar != null) {
            f6aVar.y = true;
        }
        xk7 xk7Var = new xk7(getContext(), i63Var, (byte) 1);
        this.W1 = xk7Var;
        xk7Var.setOnCloseClickListener(new kfc(this, (byte) 10));
        xk7Var.setText(K0());
        xk7Var.setCloseImageVisible(false);
        xk7Var.f.c(false, 0.0f);
        this.o2 = new dh2(this, (byte) 4);
        yk7 yk7Var = new yk7(this, getContext(), i63Var, (byte) 1);
        this.U1 = yk7Var;
        vsb.h(i2, i63Var, yk7Var);
        yk7Var.setOnSearchTextChange(new lfc(this, (byte) 1));
        hashSet.isEmpty();
        yk7Var.b.r(xd6.M0(2131745556, null), false);
        eu8 eu8Var = new eu8((byte) 16, getContext(), this);
        this.V1 = eu8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(xk7Var, 0, rwe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(yk7Var, rwe.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(eu8Var, rwe.f(1.0f, -1, 55, i5, 0, i5, 0));
        dr0 dr0Var = new dr0(getContext(), i63Var, (ra9) null);
        this.Y1 = dr0Var;
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(10.0f), hl.M(10.0f));
        vsb.h(i2, i63Var, dr0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(hl.M(12.0f), hl.M(4.0f), hl.M(12.0f), hl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = xrb.i6;
        hf0 Y = xrb.Y(xrb.v0(i6, this.J0), 6, 6);
        rsb M = vsb.M(i6);
        linearLayout.setBackground(Y);
        vsb.j(linearLayout, Y, null, M, i63Var);
        yg2 yg2Var = new yg2(24, i63Var, activity);
        this.X1 = yg2Var;
        yg2Var.b(xrb.Fi, xrb.j7, xrb.k7);
        yg2Var.setDrawUnchecked(true);
        yg2Var.a(false, false);
        yg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yg2Var, rwe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        vsb.X(textView, xrb.j5, i63Var);
        ls2.q(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, rwe.t(-2, -2, 16, 9, 0, 0, 0));
        c3f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final qfc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yg2 yg2Var2;
                byte b = r2;
                qfc qfcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        qfcVar.X1.a(!yg2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = qfcVar.S1;
                        ArrayList arrayList3 = qfcVar.l2;
                        HashSet hashSet2 = qfcVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : qfcVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hl.u1(qfcVar.U1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        ggc ggcVar = qfcVar.t2;
                                        if (ggcVar != null) {
                                            yg2 yg2Var3 = qfcVar.X1;
                                            ggcVar.a(Boolean.valueOf((yg2Var3 == null || !yg2Var3.a.q) ? false : false), hashSet2);
                                            qfcVar.t2 = null;
                                        }
                                        qfcVar.dismiss();
                                        return;
                                    }
                                    List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (jfc.b(j)) {
                                            b00.v(xd6.a0(null, null, 2131743389, ig3.s(j)), new e31(qfcVar.c, qfcVar.J0), 2131624012, 36);
                                            return;
                                        }
                                        qz4 qz4Var = new qz4(qfcVar.getContext(), qfcVar.a, j, d, new lfc(qfcVar, (byte) 0));
                                        qz4Var.b1(false);
                                        qz4Var.show();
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
        dr0Var.addView(linearLayout, rwe.t(-2, -2, 17, 0, 0, 0, 8));
        zk7 zk7Var = new zk7(this, getContext(), i63Var, (byte) 1);
        this.T1 = zk7Var;
        dr0Var.setAlpha(0.0f);
        dr0Var.setVisibility(8);
        zk7Var.setOnClickListener(new View.OnClickListener(this) {
            public final qfc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yg2 yg2Var2;
                byte b = r2;
                qfc qfcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        qfcVar.X1.a(!yg2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = qfcVar.S1;
                        ArrayList arrayList3 = qfcVar.l2;
                        HashSet hashSet2 = qfcVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : qfcVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                hl.u1(qfcVar.U1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        ggc ggcVar = qfcVar.t2;
                                        if (ggcVar != null) {
                                            yg2 yg2Var3 = qfcVar.X1;
                                            ggcVar.a(Boolean.valueOf((yg2Var3 == null || !yg2Var3.a.q) ? false : false), hashSet2);
                                            qfcVar.t2 = null;
                                        }
                                        qfcVar.dismiss();
                                        return;
                                    }
                                    List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (jfc.b(j)) {
                                            b00.v(xd6.a0(null, null, 2131743389, ig3.s(j)), new e31(qfcVar.c, qfcVar.J0), 2131624012, 36);
                                            return;
                                        }
                                        qz4 qz4Var = new qz4(qfcVar.getContext(), qfcVar.a, j, d, new lfc(qfcVar, (byte) 0));
                                        qz4Var.b1(false);
                                        qz4Var.show();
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
        dr0Var.addView(zk7Var, rwe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.u0;
        viewGroup4.addView(dr0Var, rwe.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.u0;
        viewGroup5.addView(frameLayout, rwe.f(300.0f, -1, 87, i8, 0, i8, hl.M(68.0f)));
        f6a f6aVar2 = this.j2;
        ra9 ra9Var = this.n1;
        f6aVar2.n = arrayList;
        f6aVar2.f = ra9Var;
        int i9 = this.u0;
        ra9Var.setPadding(i9, 0, i9, hl.M(60.0f));
        this.n1.j(new c8b(this, (byte) 6));
        this.n1.setOnItemClickListener(new pfc(this, i63Var, i));
        this.n1.setOnItemLongClickListener(new pfc(this));
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        this.n1.setItemAnimator(lc3Var);
        this.n1.i(new kr(this, (byte) 10));
        yk7Var.setText("");
        yk7Var.d.b(false);
        yk7Var.b(false, hashSet, new kfc(this, (byte) 11), null);
        xk7Var.setText(K0());
        ky0 ky0Var = this.o1;
        if (ky0Var != null) {
            ky0Var.setTitle(K0());
        }
        f1(false);
        d1(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(qu6.d0(this.a).j1);
        }
        h1(false, true);
    }

    @Override
    public final void H() {
        super.H();
        hl.r(this.p2);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        f6a f6aVar = new f6a(this.J0, getContext(), false);
        this.j2 = f6aVar;
        f6aVar.s = true;
        return f6aVar;
    }

    @Override
    public final CharSequence K0() {
        byte b = this.S1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return xd6.M0(2131749363, null);
                    }
                    return xd6.M0(2131743069, null);
                }
            } else {
                return xd6.M0(2131749370, null);
            }
        }
        return xd6.M0(2131749364, null);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        float max = Math.max(i, hl.m - hl.M(8.0f)) + hl.M(8.0f);
        xk7 xk7Var = this.W1;
        xk7Var.setTranslationY(max);
        float translationY = xk7Var.getTranslationY() + xk7Var.getMeasuredHeight();
        yk7 yk7Var = this.U1;
        yk7Var.setTranslationY(translationY);
        float translationY2 = yk7Var.getTranslationY() + yk7Var.getMeasuredHeight();
        eu8 eu8Var = this.V1;
        eu8Var.setTranslationY(translationY2);
        int measuredHeight = yk7Var.getMeasuredHeight() + xk7Var.getMeasuredHeight();
        this.n1.setTranslationY((eu8Var.getMeasuredHeight() + measuredHeight) - hl.M(8.0f));
    }

    public final void Z0() {
        byte b;
        if (this.b2.isEmpty() && (b = this.S1) != 1 && b != 2 && b != 4) {
            if (this.m2) {
                this.m2 = false;
                hl.e3(new kfc(this, (byte) 4), 10L);
            }
        } else if (!this.m2) {
            this.m2 = true;
            hl.e3(new kfc(this, (byte) 3), 10L);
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
            hl.r(this.p2);
            g1(true, true);
        }
    }

    public final e6a b1(e6a e6aVar) {
        TLRPC.User user = e6aVar.c;
        if (this.S1 == 4) {
            if (user == null) {
                return e6aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final qfc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    qfc qfcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = qfcVar.b2;
                            hashSet.add(Long.valueOf(j2));
                            ggc ggcVar = qfcVar.t2;
                            if (ggcVar != null) {
                                ggcVar.a(Boolean.FALSE, hashSet);
                                qfcVar.t2 = null;
                            }
                            qfcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = qfcVar.b2;
                            hashSet2.add(Long.valueOf(j2));
                            ggc ggcVar2 = qfcVar.t2;
                            if (ggcVar2 != null) {
                                ggcVar2.a(Boolean.TRUE, hashSet2);
                                qfcVar.t2 = null;
                            }
                            qfcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final qfc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    qfc qfcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = qfcVar.b2;
                            hashSet.add(Long.valueOf(j2));
                            ggc ggcVar = qfcVar.t2;
                            if (ggcVar != null) {
                                ggcVar.a(Boolean.FALSE, hashSet);
                                qfcVar.t2 = null;
                            }
                            qfcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = qfcVar.b2;
                            hashSet2.add(Long.valueOf(j2));
                            ggc ggcVar2 = qfcVar.t2;
                            if (ggcVar2 != null) {
                                ggcVar2.a(Boolean.TRUE, hashSet2);
                                qfcVar.t2 = null;
                            }
                            qfcVar.dismiss();
                            return;
                    }
                }
            };
            e6aVar.n = r2;
            e6aVar.o = r3;
            return e6aVar;
        }
        e6aVar.m = new anb(this, user, (byte) 11);
        return e6aVar;
    }

    public final int c1() {
        if (this.S1 == 4) {
            return Math.max(0, (ef7.s1(this.a).l4.F3.f() - this.s2.size()) - 1);
        }
        return 10;
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.c2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(wv2.r(this.a).f0);
            this.f2.putAll(wv2.r(this.a).h0);
            this.g2.addAll(wv2.r(this.a).i0);
            if (z) {
                g1(true, true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T2) {
            dismiss();
        } else if (i == lq7.N) {
            hl.d3(new kfc(this, (byte) 0));
        } else if (i == lq7.S0) {
            hl.d3(new kfc(this, (byte) 7));
        } else if (i == lq7.E0) {
            hl.d3(new kfc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        hl.u1(this.U1.getEditText());
        super.dismiss();
    }

    public final void e1() {
        String M0;
        if (this.S1 == 4) {
            M0 = xd6.H(',', "UserSelectorLimit", c1());
        } else {
            M0 = xd6.M0(2131753257, null);
        }
        trb trbVar = this.J0;
        ex0 ex0Var = this.c;
        new e31(ex0Var, trbVar).Q(2131623982, 36, M0).k(true);
        try {
            ex0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void f1(boolean z) {
        zk7 zk7Var = this.T1;
        boolean z2 = false;
        zk7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.S1;
        HashSet hashSet = this.b2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) xd6.M0(2131752596, null));
        } else if (hashSet.size() == 0) {
            if (xd6.a0) {
                spannableStringBuilder.append((CharSequence) xd6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) xd6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) xd6.M0(2131749442, "GiftPremiumProceedBtn"));
        }
        zk7Var.c(hashSet.size(), true);
        zk7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        zk7Var.setEnabled(z2);
    }

    public final void g1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfc.g1(boolean, boolean):void");
    }

    public final void h1(boolean z, boolean z2) {
        int S;
        int S2;
        g1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ra9 ra9Var = this.n1;
            if (i2 >= ra9Var.getChildCount()) {
                break;
            }
            View childAt = ra9Var.getChildAt(i2);
            if ((childAt instanceof w6a) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.a2;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    w6a w6aVar = (w6a) childAt;
                    w6aVar.c(((e6a) arrayList.get(S2)).j, z);
                    w6aVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.j2.l(0, i);
            f6a f6aVar = this.j2;
            f6aVar.l(i3, f6aVar.b() - i3);
        }
        f1(z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.T2);
        lq7.f(this.a).b(this, lq7.E0);
        lq7.f(this.a).b(this, lq7.N);
        lq7.f(this.a).b(this, lq7.S0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.T2);
        lq7.f(this.a).n(this, lq7.E0);
        lq7.f(this.a).n(this, lq7.N);
        lq7.f(this.a).n(this, lq7.S0);
    }

    @Override
    public final void q0() {
        super.q0();
        ra9 ra9Var = this.n1;
        if (ra9Var != null) {
            for (int i = 0; i < ra9Var.getChildCount(); i++) {
                try {
                    ra9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
        }
    }
}

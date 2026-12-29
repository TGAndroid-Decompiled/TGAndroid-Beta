package defpackage;

import android.app.Activity;
import android.content.Context;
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
import org.telegram.ui.ActionBar.e;
public final class naf extends d01 implements ax7 {
    public final byte R1;
    public final fq7 S1;
    public final eq7 T1;
    public final vv8 U1;
    public final dq7 V1;
    public final ki2 W1;
    public final ys0 X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashSet a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final HashMap e2;
    public final ArrayList f2;
    public final LinkedHashMap g2;
    public String h2;
    public jca i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public pi2 n2;
    public final oca o2;
    public int p2;
    public ce5 q2;
    public final HashSet r2;
    public nbf s2;

    public naf(Activity activity, int i, x73 x73Var) {
        super((Context) activity, (e) null, true, false, (ule) x73Var);
        this.Y1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.Z1 = arrayList;
        HashSet hashSet = new HashSet();
        this.a2 = hashSet;
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.d2 = new ArrayList();
        this.e2 = new HashMap();
        this.f2 = new ArrayList();
        this.g2 = new LinkedHashMap();
        this.j2 = nm.M(120.0f);
        this.k2 = new ArrayList();
        this.l2 = false;
        this.o2 = new oca(this, (byte) 16);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = yle.b5;
        F(i2);
        this.r = false;
        this.R1 = (byte) 4;
        jca jcaVar = this.i2;
        if (jcaVar != null) {
            jcaVar.y = true;
        }
        dq7 dq7Var = new dq7(getContext(), x73Var, (byte) 1);
        this.V1 = dq7Var;
        dq7Var.setOnCloseClickListener(new gaf(this, (byte) 10));
        dq7Var.setText(F0());
        dq7Var.setCloseImageVisible(false);
        dq7Var.f.c(false, 0.0f);
        this.n2 = new pi2(this, (byte) 4);
        eq7 eq7Var = new eq7(this, getContext(), x73Var, (byte) 1);
        this.T1 = eq7Var;
        ane.h(i2, x73Var, eq7Var);
        eq7Var.setOnSearchTextChange(new haf(this, (byte) 1));
        hashSet.isEmpty();
        eq7Var.b.s(fj6.M0(2131745365, null), false);
        vv8 vv8Var = new vv8((byte) 17, getContext(), this);
        this.U1 = vv8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(dq7Var, 0, euh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(eq7Var, euh.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(vv8Var, euh.f(1.0f, -1, 55, i5, 0, i5, 0));
        ys0 ys0Var = new ys0(getContext(), x73Var, (ch9) null);
        this.X1 = ys0Var;
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        ane.h(i2, x73Var, ys0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = yle.c6;
        qw9 W = yle.W(yle.u0(i6, this.K0), 6, 6);
        wme M = ane.M(i6);
        linearLayout.setBackground(W);
        ane.j(linearLayout, W, null, M, x73Var);
        ki2 ki2Var = new ki2(24, x73Var, activity);
        this.W1 = ki2Var;
        ki2Var.b(yle.xi, yle.d7, yle.e7);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(false, false);
        ki2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        ane.X(textView, yle.d5, x73Var);
        eu2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, euh.t(-2, -2, 16, 9, 0, 0, 0));
        u0i.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final naf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ki2 ki2Var2;
                byte b = r2;
                naf nafVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        nafVar.W1.a(!ki2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = nafVar.R1;
                        ArrayList arrayList3 = nafVar.k2;
                        HashSet hashSet2 = nafVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (k2d k2dVar : nafVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(k2dVar.id))) {
                                        arrayList4.add(k2dVar);
                                    }
                                }
                                nm.x1(nafVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        nbf nbfVar = nafVar.s2;
                                        if (nbfVar != null) {
                                            ki2 ki2Var3 = nafVar.W1;
                                            nbfVar.a(Boolean.valueOf((ki2Var3 == null || !ki2Var3.a.q) ? false : false), hashSet2);
                                            nafVar.s2 = null;
                                        }
                                        nafVar.dismiss();
                                        return;
                                    }
                                    List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((k2d) arrayList4.get(0)).id;
                                        if (faf.b(j)) {
                                            h50.w(fj6.a0(null, null, 2131743157, gj3.s(j)), new v41(nafVar.c, nafVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        x45 x45Var = new x45(nafVar.getContext(), nafVar.a, j, d, new haf(nafVar, (byte) 0));
                                        x45Var.W0(false);
                                        x45Var.show();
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
        ys0Var.addView(linearLayout, euh.t(-2, -2, 17, 0, 0, 0, 8));
        fq7 fq7Var = new fq7(this, getContext(), x73Var, (byte) 1);
        this.S1 = fq7Var;
        ys0Var.setAlpha(0.0f);
        ys0Var.setVisibility(8);
        fq7Var.setOnClickListener(new View.OnClickListener(this) {
            public final naf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ki2 ki2Var2;
                byte b = r2;
                naf nafVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        nafVar.W1.a(!ki2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = nafVar.R1;
                        ArrayList arrayList3 = nafVar.k2;
                        HashSet hashSet2 = nafVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (k2d k2dVar : nafVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(k2dVar.id))) {
                                        arrayList4.add(k2dVar);
                                    }
                                }
                                nm.x1(nafVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        nbf nbfVar = nafVar.s2;
                                        if (nbfVar != null) {
                                            ki2 ki2Var3 = nafVar.W1;
                                            nbfVar.a(Boolean.valueOf((ki2Var3 == null || !ki2Var3.a.q) ? false : false), hashSet2);
                                            nafVar.s2 = null;
                                        }
                                        nafVar.dismiss();
                                        return;
                                    }
                                    List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((k2d) arrayList4.get(0)).id;
                                        if (faf.b(j)) {
                                            h50.w(fj6.a0(null, null, 2131743157, gj3.s(j)), new v41(nafVar.c, nafVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        x45 x45Var = new x45(nafVar.getContext(), nafVar.a, j, d, new haf(nafVar, (byte) 0));
                                        x45Var.W0(false);
                                        x45Var.show();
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
        ys0Var.addView(fq7Var, euh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(ys0Var, euh.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, euh.f(300.0f, -1, 87, i8, 0, i8, nm.M(68.0f)));
        jca jcaVar2 = this.i2;
        ch9 ch9Var = this.m1;
        jcaVar2.n = arrayList;
        jcaVar2.f = ch9Var;
        int i9 = this.v0;
        ch9Var.setPadding(i9, 0, i9, nm.M(60.0f));
        this.m1.l(new aua(this, (byte) 17));
        this.m1.setOnItemClickListener(new maf(this, x73Var, i));
        this.m1.setOnItemLongClickListener(new maf(this));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.m1.setItemAnimator(re3Var);
        this.m1.i(new ws(this, (byte) 14));
        eq7Var.setText("");
        eq7Var.d.b(false);
        eq7Var.b(false, hashSet, new gaf(this, (byte) 11), null);
        dq7Var.setText(F0());
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(zz6.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override
    public final void C() {
        super.C();
        nm.r(this.o2);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        jca jcaVar = new jca(this.K0, getContext(), false);
        this.i2 = jcaVar;
        jcaVar.s = true;
        return jcaVar;
    }

    @Override
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return fj6.M0(2131749271, null);
                    }
                    return fj6.M0(2131742835, null);
                }
            } else {
                return fj6.M0(2131749278, null);
            }
        }
        return fj6.M0(2131749272, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, nm.m - nm.M(8.0f)) + nm.M(8.0f);
        dq7 dq7Var = this.V1;
        dq7Var.setTranslationY(max);
        float translationY = dq7Var.getTranslationY() + dq7Var.getMeasuredHeight();
        eq7 eq7Var = this.T1;
        eq7Var.setTranslationY(translationY);
        float translationY2 = eq7Var.getTranslationY() + eq7Var.getMeasuredHeight();
        vv8 vv8Var = this.U1;
        vv8Var.setTranslationY(translationY2);
        int measuredHeight = eq7Var.getMeasuredHeight() + dq7Var.getMeasuredHeight();
        this.m1.setTranslationY((vv8Var.getMeasuredHeight() + measuredHeight) - nm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (this.a2.isEmpty() && (b = this.R1) != 1 && b != 2 && b != 4) {
            if (this.l2) {
                this.l2 = false;
                nm.i3(new gaf(this, (byte) 4), 10L);
            }
        } else if (!this.l2) {
            this.l2 = true;
            nm.i3(new gaf(this, (byte) 3), 10L);
        }
    }

    public final void V0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.T1.setText("");
            nm.r(this.o2);
            b1(true, true);
        }
    }

    public final ica W0(ica icaVar) {
        k2d k2dVar = icaVar.c;
        if (this.R1 == 4) {
            if (k2dVar == null) {
                return icaVar;
            }
            final long j = k2dVar.id;
            ?? r2 = new View.OnClickListener(this) {
                public final naf b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    naf nafVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = nafVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            nbf nbfVar = nafVar.s2;
                            if (nbfVar != null) {
                                nbfVar.a(Boolean.FALSE, hashSet);
                                nafVar.s2 = null;
                            }
                            nafVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = nafVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            nbf nbfVar2 = nafVar.s2;
                            if (nbfVar2 != null) {
                                nbfVar2.a(Boolean.TRUE, hashSet2);
                                nafVar.s2 = null;
                            }
                            nafVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final naf b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    naf nafVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = nafVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            nbf nbfVar = nafVar.s2;
                            if (nbfVar != null) {
                                nbfVar.a(Boolean.FALSE, hashSet);
                                nafVar.s2 = null;
                            }
                            nafVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = nafVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            nbf nbfVar2 = nafVar.s2;
                            if (nbfVar2 != null) {
                                nbfVar2.a(Boolean.TRUE, hashSet2);
                                nafVar.s2 = null;
                            }
                            nafVar.dismiss();
                            return;
                    }
                }
            };
            icaVar.n = r2;
            icaVar.o = r3;
            return icaVar;
        }
        icaVar.m = new hge(this, k2dVar, (byte) 13);
        return icaVar;
    }

    @Override
    public final void X(Configuration configuration) {
        b1(false, true);
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (mk7.w1(this.a).r4.O3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(jx2.r(this.a).i0);
            this.e2.putAll(jx2.r(this.a).k0);
            this.f2.addAll(jx2.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String M0;
        if (this.R1 == 4) {
            M0 = fj6.H(',', "UserSelectorLimit", X0());
        } else {
            M0 = fj6.M0(2131753227, null);
        }
        ule uleVar = this.K0;
        uy0 uy0Var = this.c;
        new v41(uy0Var, uleVar).Q(2131623982, 36, M0).k(true);
        try {
            uy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        fq7 fq7Var = this.S1;
        boolean z2 = false;
        fq7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131752566, null));
        } else if (hashSet.size() == 0) {
            if (fj6.a0) {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) fj6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749350, "GiftPremiumProceedBtn"));
        }
        fq7Var.c(hashSet.size(), true);
        fq7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        fq7Var.setEnabled(z2);
    }

    public final void b1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.naf.b1(boolean, boolean):void");
    }

    public final void c1(boolean z, boolean z2) {
        int U;
        int U2;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i2 >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i2);
            if ((childAt instanceof bda) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.Z1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    bda bdaVar = (bda) childAt;
                    bdaVar.c(((ica) arrayList.get(U2)).j, z);
                    bdaVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.i2.m(0, i);
            jca jcaVar = this.i2;
            jcaVar.m(i3, jcaVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V2) {
            dismiss();
        } else if (i == ex7.N) {
            nm.h3(new gaf(this, (byte) 0));
        } else if (i == ex7.U0) {
            nm.h3(new gaf(this, (byte) 7));
        } else if (i == ex7.G0) {
            nm.h3(new gaf(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        nm.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        ch9 ch9Var = this.m1;
        if (ch9Var != null) {
            for (int i = 0; i < ch9Var.getChildCount(); i++) {
                try {
                    ch9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.V2);
        ex7.f(this.a).b(this, ex7.G0);
        ex7.f(this.a).b(this, ex7.N);
        ex7.f(this.a).b(this, ex7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.V2);
        ex7.f(this.a).n(this, ex7.G0);
        ex7.f(this.a).n(this, ex7.N);
        ex7.f(this.a).n(this, ex7.U0);
    }
}

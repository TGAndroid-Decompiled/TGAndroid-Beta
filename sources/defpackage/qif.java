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
public final class qif extends sz0 implements ss7 {
    public final byte R1;
    public final zl7 S1;
    public final yl7 T1;
    public final ti8 U1;
    public final xl7 V1;
    public final xg2 W1;
    public final os0 X1;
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
    public j6a i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public ch2 n2;
    public final o6a o2;
    public int p2;
    public ib5 q2;
    public final HashSet r2;
    public rjf s2;

    public qif(Activity activity, int i, i63 i63Var) {
        super((Context) activity, (e) null, true, false, (wue) i63Var);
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
        this.j2 = pm.M(120.0f);
        this.k2 = new ArrayList();
        this.l2 = false;
        this.o2 = new o6a(this, (byte) 17);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = ave.b5;
        F(i2);
        this.r = false;
        this.R1 = (byte) 4;
        j6a j6aVar = this.i2;
        if (j6aVar != null) {
            j6aVar.y = true;
        }
        xl7 xl7Var = new xl7(getContext(), i63Var, (byte) 1);
        this.V1 = xl7Var;
        xl7Var.setOnCloseClickListener(new jif(this, (byte) 10));
        xl7Var.setText(E0());
        xl7Var.setCloseImageVisible(false);
        xl7Var.f.c(false, 0.0f);
        this.n2 = new ch2(this, (byte) 4);
        yl7 yl7Var = new yl7(this, getContext(), i63Var, (byte) 1);
        this.T1 = yl7Var;
        bwe.h(i2, i63Var, yl7Var);
        yl7Var.setOnSearchTextChange(new kif(this, (byte) 1));
        hashSet.isEmpty();
        yl7Var.b.s(rf6.M0(2131745365, null), false);
        ti8 ti8Var = new ti8((byte) 19, getContext(), this);
        this.U1 = ti8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(xl7Var, 0, g2i.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(yl7Var, g2i.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(ti8Var, g2i.f(1.0f, -1, 55, i5, 0, i5, 0));
        os0 os0Var = new os0(getContext(), i63Var, (rb9) null);
        this.X1 = os0Var;
        os0Var.setClickable(true);
        os0Var.setOrientation(1);
        os0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        bwe.h(i2, i63Var, os0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = ave.c6;
        rq9 W = ave.W(ave.u0(i6, this.K0), 6, 6);
        xve M = bwe.M(i6);
        linearLayout.setBackground(W);
        bwe.j(linearLayout, W, null, M, i63Var);
        xg2 xg2Var = new xg2(24, i63Var, activity);
        this.W1 = xg2Var;
        xg2Var.b(ave.xi, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        bwe.X(textView, ave.d5, i63Var);
        os2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        u8i.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final qif b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xg2 xg2Var2;
                byte b = r2;
                qif qifVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        qifVar.W1.a(!xg2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = qifVar.R1;
                        ArrayList arrayList3 = qifVar.k2;
                        HashSet hashSet2 = qifVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (s8d s8dVar : qifVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(s8dVar.id))) {
                                        arrayList4.add(s8dVar);
                                    }
                                }
                                pm.x1(qifVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        rjf rjfVar = qifVar.s2;
                                        if (rjfVar != null) {
                                            xg2 xg2Var3 = qifVar.W1;
                                            rjfVar.a(Boolean.valueOf((xg2Var3 == null || !xg2Var3.a.q) ? false : false), hashSet2);
                                            qifVar.s2 = null;
                                        }
                                        qifVar.dismiss();
                                        return;
                                    }
                                    List d = fp0.d(fp0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((s8d) arrayList4.get(0)).id;
                                        if (iif.b(j)) {
                                            c50.w(rf6.a0(null, null, 2131743155, nth.s(j)), new j41(qifVar.c, qifVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        d25 d25Var = new d25(qifVar.getContext(), qifVar.a, j, d, new kif(qifVar, (byte) 0));
                                        d25Var.W0(false);
                                        d25Var.show();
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
        os0Var.addView(linearLayout, g2i.t(-2, -2, 17, 0, 0, 0, 8));
        zl7 zl7Var = new zl7(this, getContext(), i63Var, (byte) 1);
        this.S1 = zl7Var;
        os0Var.setAlpha(0.0f);
        os0Var.setVisibility(8);
        zl7Var.setOnClickListener(new View.OnClickListener(this) {
            public final qif b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xg2 xg2Var2;
                byte b = r2;
                qif qifVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        qifVar.W1.a(!xg2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = qifVar.R1;
                        ArrayList arrayList3 = qifVar.k2;
                        HashSet hashSet2 = qifVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (s8d s8dVar : qifVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(s8dVar.id))) {
                                        arrayList4.add(s8dVar);
                                    }
                                }
                                pm.x1(qifVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        rjf rjfVar = qifVar.s2;
                                        if (rjfVar != null) {
                                            xg2 xg2Var3 = qifVar.W1;
                                            rjfVar.a(Boolean.valueOf((xg2Var3 == null || !xg2Var3.a.q) ? false : false), hashSet2);
                                            qifVar.s2 = null;
                                        }
                                        qifVar.dismiss();
                                        return;
                                    }
                                    List d = fp0.d(fp0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((s8d) arrayList4.get(0)).id;
                                        if (iif.b(j)) {
                                            c50.w(rf6.a0(null, null, 2131743155, nth.s(j)), new j41(qifVar.c, qifVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        d25 d25Var = new d25(qifVar.getContext(), qifVar.a, j, d, new kif(qifVar, (byte) 0));
                                        d25Var.W0(false);
                                        d25Var.show();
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
        os0Var.addView(zl7Var, g2i.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(os0Var, g2i.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, g2i.f(300.0f, -1, 87, i8, 0, i8, pm.M(68.0f)));
        j6a j6aVar2 = this.i2;
        rb9 rb9Var = this.m1;
        j6aVar2.n = arrayList;
        j6aVar2.f = rb9Var;
        int i9 = this.v0;
        rb9Var.setPadding(i9, 0, i9, pm.M(60.0f));
        this.m1.l(new pma(this, (byte) 18));
        this.m1.setOnItemClickListener(new pif(this, i63Var, i));
        this.m1.setOnItemLongClickListener(new pif(this));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.m1.setItemAnimator(ad3Var);
        this.m1.i(new ys(this, (byte) 15));
        yl7Var.setText("");
        yl7Var.d.b(false);
        yl7Var.b(false, hashSet, new jif(this, (byte) 11), null);
        xl7Var.setText(E0());
        pz0 pz0Var = this.n1;
        if (pz0Var != null) {
            pz0Var.setTitle(E0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(cw6.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        j6a j6aVar = new j6a(this.K0, getContext(), false);
        this.i2 = j6aVar;
        j6aVar.s = true;
        return j6aVar;
    }

    @Override
    public final void C() {
        super.C();
        pm.r(this.o2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.R1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return rf6.M0(2131749271, null);
                    }
                    return rf6.M0(2131742833, null);
                }
            } else {
                return rf6.M0(2131749278, null);
            }
        }
        return rf6.M0(2131749272, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, pm.m - pm.M(8.0f)) + pm.M(8.0f);
        xl7 xl7Var = this.V1;
        xl7Var.setTranslationY(max);
        float translationY = xl7Var.getTranslationY() + xl7Var.getMeasuredHeight();
        yl7 yl7Var = this.T1;
        yl7Var.setTranslationY(translationY);
        float translationY2 = yl7Var.getTranslationY() + yl7Var.getMeasuredHeight();
        ti8 ti8Var = this.U1;
        ti8Var.setTranslationY(translationY2);
        int measuredHeight = yl7Var.getMeasuredHeight() + xl7Var.getMeasuredHeight();
        this.m1.setTranslationY((ti8Var.getMeasuredHeight() + measuredHeight) - pm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (this.a2.isEmpty() && (b = this.R1) != 1 && b != 2 && b != 4) {
            if (this.l2) {
                this.l2 = false;
                pm.i3(new jif(this, (byte) 4), 10L);
            }
        } else if (!this.l2) {
            this.l2 = true;
            pm.i3(new jif(this, (byte) 3), 10L);
        }
    }

    public final void V0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.T1.setText("");
            pm.r(this.o2);
            b1(true, true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    public final i6a W0(i6a i6aVar) {
        s8d s8dVar = i6aVar.c;
        if (this.R1 == 4) {
            if (s8dVar == null) {
                return i6aVar;
            }
            final long j = s8dVar.id;
            ?? r2 = new View.OnClickListener(this) {
                public final qif b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    qif qifVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = qifVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            rjf rjfVar = qifVar.s2;
                            if (rjfVar != null) {
                                rjfVar.a(Boolean.FALSE, hashSet);
                                qifVar.s2 = null;
                            }
                            qifVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = qifVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            rjf rjfVar2 = qifVar.s2;
                            if (rjfVar2 != null) {
                                rjfVar2.a(Boolean.TRUE, hashSet2);
                                qifVar.s2 = null;
                            }
                            qifVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final qif b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    qif qifVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = qifVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            rjf rjfVar = qifVar.s2;
                            if (rjfVar != null) {
                                rjfVar.a(Boolean.FALSE, hashSet);
                                qifVar.s2 = null;
                            }
                            qifVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = qifVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            rjf rjfVar2 = qifVar.s2;
                            if (rjfVar2 != null) {
                                rjfVar2.a(Boolean.TRUE, hashSet2);
                                qifVar.s2 = null;
                            }
                            qifVar.dismiss();
                            return;
                    }
                }
            };
            i6aVar.n = r2;
            i6aVar.o = r3;
            return i6aVar;
        }
        i6aVar.m = new kpe(this, s8dVar, (byte) 12);
        return i6aVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (gg7.w1(this.a).r4.O3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(uv2.r(this.a).i0);
            this.e2.putAll(uv2.r(this.a).k0);
            this.f2.addAll(uv2.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String M0;
        if (this.R1 == 4) {
            M0 = rf6.H(',', "UserSelectorLimit", X0());
        } else {
            M0 = rf6.M0(2131753227, null);
        }
        wue wueVar = this.K0;
        jy0 jy0Var = this.c;
        new j41(jy0Var, wueVar).Q(2131623982, 36, M0).k(true);
        try {
            jy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        zl7 zl7Var = this.S1;
        boolean z2 = false;
        zl7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131752566, null));
        } else if (hashSet.size() == 0) {
            if (rf6.a0) {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) rf6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749350, "GiftPremiumProceedBtn"));
        }
        zl7Var.c(hashSet.size(), true);
        zl7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        zl7Var.setEnabled(z2);
    }

    public final void b1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qif.b1(boolean, boolean):void");
    }

    public final void c1(boolean z, boolean z2) {
        int U;
        int U2;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i2 >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i2);
            if ((childAt instanceof b7a) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.Z1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    b7a b7aVar = (b7a) childAt;
                    b7aVar.c(((i6a) arrayList.get(U2)).j, z);
                    b7aVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.i2.m(0, i);
            j6a j6aVar = this.i2;
            j6aVar.m(i3, j6aVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V2) {
            dismiss();
        } else if (i == ws7.N) {
            pm.h3(new jif(this, (byte) 0));
        } else if (i == ws7.U0) {
            pm.h3(new jif(this, (byte) 7));
        } else if (i == ws7.G0) {
            pm.h3(new jif(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        pm.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        rb9 rb9Var = this.m1;
        if (rb9Var != null) {
            for (int i = 0; i < rb9Var.getChildCount(); i++) {
                try {
                    rb9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.V2);
        ws7.f(this.a).b(this, ws7.G0);
        ws7.f(this.a).b(this, ws7.N);
        ws7.f(this.a).b(this, ws7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.V2);
        ws7.f(this.a).n(this, ws7.G0);
        ws7.f(this.a).n(this, ws7.N);
        ws7.f(this.a).n(this, ws7.U0);
    }
}

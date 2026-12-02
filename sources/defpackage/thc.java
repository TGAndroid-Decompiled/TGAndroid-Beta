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
public final class thc extends lz0 implements as7 {
    public final byte O1;
    public final pm7 P1;
    public final om7 Q1;
    public final yv8 R1;
    public final nm7 S1;
    public final di2 T1;
    public final as0 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public y7a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ji2 k2;
    public final ppa l2;
    public int m2;
    public r95 n2;
    public final HashSet o2;
    public jic p2;

    public thc(Activity activity, int i, v73 v73Var) {
        super(activity, null, true, false, v73Var);
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.a2 = new ArrayList();
        this.b2 = new HashMap();
        this.c2 = new ArrayList();
        this.d2 = new LinkedHashMap();
        this.g2 = ol.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new ppa(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = xtb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        y7a y7aVar = this.f2;
        if (y7aVar != null) {
            y7aVar.y = true;
        }
        nm7 nm7Var = new nm7(getContext(), v73Var, (byte) 1);
        this.S1 = nm7Var;
        nm7Var.setOnCloseClickListener(new nhc(this, (byte) 10));
        nm7Var.setText(E0());
        nm7Var.setCloseImageVisible(false);
        nm7Var.f.c(false, 0.0f);
        this.k2 = new ji2(this, (byte) 4);
        om7 om7Var = new om7(this, getContext(), v73Var, (byte) 1);
        this.Q1 = om7Var;
        vub.h(i2, v73Var, om7Var);
        om7Var.setOnSearchTextChange(new ohc(this, (byte) 1));
        hashSet.isEmpty();
        om7Var.b.s(pf6.M0(2131745551, null), false);
        yv8 yv8Var = new yv8((byte) 15, getContext(), this);
        this.R1 = yv8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(nm7Var, 0, tye.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(om7Var, tye.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(yv8Var, tye.f(1.0f, -1, 55, i5, 0, i5, 0));
        as0 as0Var = new as0(getContext(), v73Var, (mc9) null);
        this.U1 = as0Var;
        as0Var.setClickable(true);
        as0Var.setOrientation(1);
        as0Var.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(10.0f));
        vub.h(i2, v73Var, as0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), ol.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = xtb.i6;
        eg0 Y = xtb.Y(xtb.v0(i6, this.H0), 6, 6);
        rub M = vub.M(i6);
        linearLayout.setBackground(Y);
        vub.j(linearLayout, Y, null, M, v73Var);
        di2 di2Var = new di2(24, v73Var, activity);
        this.T1 = di2Var;
        di2Var.b(xtb.Fi, xtb.j7, xtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(di2Var, tye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        vub.X(textView, xtb.j5, v73Var);
        wt2.r(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, tye.t(-2, -2, 16, 9, 0, 0, 0));
        e5f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final thc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                di2 di2Var2;
                byte b = r2;
                thc thcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        thcVar.T1.a(!di2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = thcVar.O1;
                        ArrayList arrayList3 = thcVar.h2;
                        HashSet hashSet2 = thcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : thcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ol.u1(thcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        jic jicVar = thcVar.p2;
                                        if (jicVar != null) {
                                            di2 di2Var3 = thcVar.T1;
                                            jicVar.a(Boolean.valueOf((di2Var3 == null || !di2Var3.a.q) ? false : false), hashSet2);
                                            thcVar.p2 = null;
                                        }
                                        thcVar.dismiss();
                                        return;
                                    }
                                    List d = lo0.d(lo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (mhc.b(j)) {
                                            z00.v(pf6.a0(null, null, 2131743383, uh3.s(j)), new b41(thcVar.c, thcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        h15 h15Var = new h15(thcVar.getContext(), thcVar.a, j, d, new ohc(thcVar, (byte) 0));
                                        h15Var.V0(false);
                                        h15Var.show();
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
        as0Var.addView(linearLayout, tye.t(-2, -2, 17, 0, 0, 0, 8));
        pm7 pm7Var = new pm7(this, getContext(), v73Var, (byte) 1);
        this.P1 = pm7Var;
        as0Var.setAlpha(0.0f);
        as0Var.setVisibility(8);
        pm7Var.setOnClickListener(new View.OnClickListener(this) {
            public final thc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                di2 di2Var2;
                byte b = r2;
                thc thcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        thcVar.T1.a(!di2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = thcVar.O1;
                        ArrayList arrayList3 = thcVar.h2;
                        HashSet hashSet2 = thcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : thcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ol.u1(thcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        jic jicVar = thcVar.p2;
                                        if (jicVar != null) {
                                            di2 di2Var3 = thcVar.T1;
                                            jicVar.a(Boolean.valueOf((di2Var3 == null || !di2Var3.a.q) ? false : false), hashSet2);
                                            thcVar.p2 = null;
                                        }
                                        thcVar.dismiss();
                                        return;
                                    }
                                    List d = lo0.d(lo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (mhc.b(j)) {
                                            z00.v(pf6.a0(null, null, 2131743383, uh3.s(j)), new b41(thcVar.c, thcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        h15 h15Var = new h15(thcVar.getContext(), thcVar.a, j, d, new ohc(thcVar, (byte) 0));
                                        h15Var.V0(false);
                                        h15Var.show();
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
        as0Var.addView(pm7Var, tye.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(as0Var, tye.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, tye.f(300.0f, -1, 87, i8, 0, i8, ol.M(68.0f)));
        y7a y7aVar2 = this.f2;
        mc9 mc9Var = this.j1;
        y7aVar2.n = arrayList;
        y7aVar2.f = mc9Var;
        int i9 = this.s0;
        mc9Var.setPadding(i9, 0, i9, ol.M(60.0f));
        this.j1.j(new q6b(this, (byte) 7));
        this.j1.setOnItemClickListener(new shc(this, v73Var, i));
        this.j1.setOnItemLongClickListener(new shc(this));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new wr(this, (byte) 10));
        om7Var.setText("");
        om7Var.d.b(false);
        om7Var.b(false, hashSet, new nhc(this, (byte) 11), null);
        nm7Var.setText(E0());
        hz0 hz0Var = this.k1;
        if (hz0Var != null) {
            hz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(hw6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        y7a y7aVar = new y7a(this.H0, getContext(), false);
        this.f2 = y7aVar;
        y7aVar.s = true;
        return y7aVar;
    }

    @Override
    public final void E() {
        super.E();
        ol.r(this.l2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return pf6.M0(2131749363, null);
                    }
                    return pf6.M0(2131743063, null);
                }
            } else {
                return pf6.M0(2131749370, null);
            }
        }
        return pf6.M0(2131749364, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, ol.m - ol.M(8.0f)) + ol.M(8.0f);
        nm7 nm7Var = this.S1;
        nm7Var.setTranslationY(max);
        float translationY = nm7Var.getTranslationY() + nm7Var.getMeasuredHeight();
        om7 om7Var = this.Q1;
        om7Var.setTranslationY(translationY);
        float translationY2 = om7Var.getTranslationY() + om7Var.getMeasuredHeight();
        yv8 yv8Var = this.R1;
        yv8Var.setTranslationY(translationY2);
        int measuredHeight = om7Var.getMeasuredHeight() + nm7Var.getMeasuredHeight();
        this.j1.setTranslationY((yv8Var.getMeasuredHeight() + measuredHeight) - ol.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                ol.e3(new nhc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            ol.e3(new nhc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            ol.r(this.l2);
            a1(true, true);
        }
    }

    public final x7a V0(x7a x7aVar) {
        TLRPC.User user = x7aVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return x7aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final thc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    thc thcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = thcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            jic jicVar = thcVar.p2;
                            if (jicVar != null) {
                                jicVar.a(Boolean.FALSE, hashSet);
                                thcVar.p2 = null;
                            }
                            thcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = thcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            jic jicVar2 = thcVar.p2;
                            if (jicVar2 != null) {
                                jicVar2.a(Boolean.TRUE, hashSet2);
                                thcVar.p2 = null;
                            }
                            thcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final thc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    thc thcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = thcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            jic jicVar = thcVar.p2;
                            if (jicVar != null) {
                                jicVar.a(Boolean.FALSE, hashSet);
                                thcVar.p2 = null;
                            }
                            thcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = thcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            jic jicVar2 = thcVar.p2;
                            if (jicVar2 != null) {
                                jicVar2.a(Boolean.TRUE, hashSet2);
                                thcVar.p2 = null;
                            }
                            thcVar.dismiss();
                            return;
                    }
                }
            };
            x7aVar.n = r2;
            x7aVar.o = r3;
            return x7aVar;
        }
        x7aVar.m = new aob(this, user, (byte) 12);
        return x7aVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (zg7.s1(this.a).l4.F3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(ix2.r(this.a).f0);
            this.b2.putAll(ix2.r(this.a).h0);
            this.c2.addAll(ix2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = pf6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = pf6.M0(2131753257, null);
        }
        stb stbVar = this.H0;
        by0 by0Var = this.c;
        new b41(by0Var, stbVar).Q(2131623982, 36, M0).k(true);
        try {
            by0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        pm7 pm7Var = this.P1;
        boolean z2 = false;
        pm7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) pf6.M0(2131752596, null));
        } else if (hashSet.size() == 0) {
            if (pf6.a0) {
                spannableStringBuilder.append((CharSequence) pf6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) pf6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) pf6.M0(2131749442, "GiftPremiumProceedBtn"));
        }
        pm7Var.c(hashSet.size(), true);
        pm7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        pm7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.thc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int S;
        int S2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            mc9 mc9Var = this.j1;
            if (i2 >= mc9Var.getChildCount()) {
                break;
            }
            View childAt = mc9Var.getChildAt(i2);
            if ((childAt instanceof p8a) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    p8a p8aVar = (p8a) childAt;
                    p8aVar.c(((x7a) arrayList.get(S2)).j, z);
                    p8aVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            y7a y7aVar = this.f2;
            y7aVar.m(i3, y7aVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.T2) {
            dismiss();
        } else if (i == es7.N) {
            ol.d3(new nhc(this, (byte) 0));
        } else if (i == es7.S0) {
            ol.d3(new nhc(this, (byte) 7));
        } else if (i == es7.E0) {
            ol.d3(new nhc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        ol.u1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        mc9 mc9Var = this.j1;
        if (mc9Var != null) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                try {
                    mc9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.T2);
        es7.f(this.a).b(this, es7.E0);
        es7.f(this.a).b(this, es7.N);
        es7.f(this.a).b(this, es7.S0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.T2);
        es7.f(this.a).n(this, es7.E0);
        es7.f(this.a).n(this, es7.N);
        es7.f(this.a).n(this, es7.S0);
    }
}

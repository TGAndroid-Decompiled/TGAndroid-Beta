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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gge extends e11 implements a38 {
    public final byte R1;
    public final ew7 S1;
    public final dw7 T1;
    public final u79 U1;
    public final cw7 V1;
    public final wk2 W1;
    public final vt0 X1;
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
    public ska i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public bl2 n2;
    public final d3b o2;
    public int p2;
    public ei5 q2;
    public final HashSet r2;
    public jhe s2;

    public gge(Activity activity, int i, ta3 ta3Var) {
        super((Context) activity, (e) null, true, false, (krd) ta3Var);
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
        this.j2 = an.M(120.0f);
        this.k2 = new ArrayList();
        this.l2 = false;
        this.o2 = new d3b(this, (byte) 12);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = ord.b5;
        G(i2);
        this.r = false;
        this.R1 = (byte) 4;
        ska skaVar = this.i2;
        if (skaVar != null) {
            skaVar.y = true;
        }
        cw7 cw7Var = new cw7(getContext(), ta3Var, (byte) 1);
        this.V1 = cw7Var;
        cw7Var.setOnCloseClickListener(new age(this, (byte) 10));
        cw7Var.setText(F0());
        cw7Var.setCloseImageVisible(false);
        cw7Var.f.c(false, 0.0f);
        this.n2 = new bl2(this, (byte) 4);
        dw7 dw7Var = new dw7(this, getContext(), ta3Var, (byte) 1);
        this.T1 = dw7Var;
        qsd.h(i2, ta3Var, dw7Var);
        dw7Var.setOnSearchTextChange(new bge(this, (byte) 1));
        hashSet.isEmpty();
        dw7Var.b.s(qo6.M0(2131745398, null), false);
        u79 u79Var = new u79((byte) 16, getContext(), this);
        this.U1 = u79Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(cw7Var, 0, tzg.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(dw7Var, tzg.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(u79Var, tzg.f(1.0f, -1, 55, i5, 0, i5, 0));
        vt0 vt0Var = new vt0(getContext(), ta3Var, (oo9) null);
        this.X1 = vt0Var;
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        qsd.h(i2, ta3Var, vt0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = ord.c6;
        e4a W = ord.W(ord.u0(i6, this.K0), 6, 6);
        msd M = qsd.M(i6);
        linearLayout.setBackground(W);
        qsd.j(linearLayout, W, null, M, ta3Var);
        wk2 wk2Var = new wk2(24, ta3Var, activity);
        this.W1 = wk2Var;
        wk2Var.b(ord.xi, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(false, false);
        wk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        qsd.X(textView, ord.d5, ta3Var);
        sw2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        m6h.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final gge b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wk2 wk2Var2;
                byte b = r2;
                gge ggeVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ggeVar.W1.a(!wk2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ggeVar.R1;
                        ArrayList arrayList3 = ggeVar.k2;
                        HashSet hashSet2 = ggeVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ggeVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                an.x1(ggeVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        jhe jheVar = ggeVar.s2;
                                        if (jheVar != null) {
                                            wk2 wk2Var3 = ggeVar.W1;
                                            jheVar.a(Boolean.valueOf((wk2Var3 == null || !wk2Var3.a.q) ? false : false), hashSet2);
                                            ggeVar.s2 = null;
                                        }
                                        ggeVar.dismiss();
                                        return;
                                    }
                                    List d = jq0.d(jq0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (zfe.b(j)) {
                                            w50.w(qo6.a0(null, null, 2131743191, dm3.s(j)), new x51(ggeVar.c, ggeVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        x85 x85Var = new x85(ggeVar.getContext(), ggeVar.a, j, d, new bge(ggeVar, (byte) 0));
                                        x85Var.W0(false);
                                        x85Var.show();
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
        vt0Var.addView(linearLayout, tzg.t(-2, -2, 17, 0, 0, 0, 8));
        ew7 ew7Var = new ew7(this, getContext(), ta3Var, (byte) 1);
        this.S1 = ew7Var;
        vt0Var.setAlpha(0.0f);
        vt0Var.setVisibility(8);
        ew7Var.setOnClickListener(new View.OnClickListener(this) {
            public final gge b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wk2 wk2Var2;
                byte b = r2;
                gge ggeVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ggeVar.W1.a(!wk2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ggeVar.R1;
                        ArrayList arrayList3 = ggeVar.k2;
                        HashSet hashSet2 = ggeVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ggeVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                an.x1(ggeVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        jhe jheVar = ggeVar.s2;
                                        if (jheVar != null) {
                                            wk2 wk2Var3 = ggeVar.W1;
                                            jheVar.a(Boolean.valueOf((wk2Var3 == null || !wk2Var3.a.q) ? false : false), hashSet2);
                                            ggeVar.s2 = null;
                                        }
                                        ggeVar.dismiss();
                                        return;
                                    }
                                    List d = jq0.d(jq0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (zfe.b(j)) {
                                            w50.w(qo6.a0(null, null, 2131743191, dm3.s(j)), new x51(ggeVar.c, ggeVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        x85 x85Var = new x85(ggeVar.getContext(), ggeVar.a, j, d, new bge(ggeVar, (byte) 0));
                                        x85Var.W0(false);
                                        x85Var.show();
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
        vt0Var.addView(ew7Var, tzg.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(vt0Var, tzg.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, tzg.f(300.0f, -1, 87, i8, 0, i8, an.M(68.0f)));
        ska skaVar2 = this.i2;
        oo9 oo9Var = this.m1;
        skaVar2.n = arrayList;
        skaVar2.f = oo9Var;
        int i9 = this.v0;
        oo9Var.setPadding(i9, 0, i9, an.M(60.0f));
        this.m1.l(new ncb(this, (byte) 11));
        this.m1.setOnItemClickListener(new fge(this, ta3Var, i));
        this.m1.setOnItemLongClickListener(new fge(this));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.m1.setItemAnimator(lh3Var);
        this.m1.i(new kt(this, (byte) 14));
        dw7Var.setText("");
        dw7Var.d.b(false);
        dw7Var.b(false, hashSet, new age(this, (byte) 11), null);
        cw7Var.setText(F0());
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(q57.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override
    public final void C() {
        super.C();
        an.r(this.o2);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        ska skaVar = new ska(this.K0, getContext(), false);
        this.i2 = skaVar;
        skaVar.s = true;
        return skaVar;
    }

    @Override
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return qo6.M0(2131749271, null);
                    }
                    return qo6.M0(2131742870, null);
                }
            } else {
                return qo6.M0(2131749278, null);
            }
        }
        return qo6.M0(2131749272, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, an.m - an.M(8.0f)) + an.M(8.0f);
        cw7 cw7Var = this.V1;
        cw7Var.setTranslationY(max);
        float translationY = cw7Var.getTranslationY() + cw7Var.getMeasuredHeight();
        dw7 dw7Var = this.T1;
        dw7Var.setTranslationY(translationY);
        float translationY2 = dw7Var.getTranslationY() + dw7Var.getMeasuredHeight();
        u79 u79Var = this.U1;
        u79Var.setTranslationY(translationY2);
        int measuredHeight = dw7Var.getMeasuredHeight() + cw7Var.getMeasuredHeight();
        this.m1.setTranslationY((u79Var.getMeasuredHeight() + measuredHeight) - an.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (this.a2.isEmpty() && (b = this.R1) != 1 && b != 2 && b != 4) {
            if (this.l2) {
                this.l2 = false;
                an.i3(new age(this, (byte) 4), 10L);
            }
        } else if (!this.l2) {
            this.l2 = true;
            an.i3(new age(this, (byte) 3), 10L);
        }
    }

    public final void V0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.T1.setText("");
            an.r(this.o2);
            b1(true, true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    public final rka W0(rka rkaVar) {
        TLRPC.User user = rkaVar.c;
        if (this.R1 == 4) {
            if (user == null) {
                return rkaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final gge b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    gge ggeVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ggeVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            jhe jheVar = ggeVar.s2;
                            if (jheVar != null) {
                                jheVar.a(Boolean.FALSE, hashSet);
                                ggeVar.s2 = null;
                            }
                            ggeVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ggeVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            jhe jheVar2 = ggeVar.s2;
                            if (jheVar2 != null) {
                                jheVar2.a(Boolean.TRUE, hashSet2);
                                ggeVar.s2 = null;
                            }
                            ggeVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final gge b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    gge ggeVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ggeVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            jhe jheVar = ggeVar.s2;
                            if (jheVar != null) {
                                jheVar.a(Boolean.FALSE, hashSet);
                                ggeVar.s2 = null;
                            }
                            ggeVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ggeVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            jhe jheVar2 = ggeVar.s2;
                            if (jheVar2 != null) {
                                jheVar2.a(Boolean.TRUE, hashSet2);
                                ggeVar.s2 = null;
                            }
                            ggeVar.dismiss();
                            return;
                    }
                }
            };
            rkaVar.n = r2;
            rkaVar.o = r3;
            return rkaVar;
        }
        rkaVar.m = new tld(this, user, (byte) 13);
        return rkaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (kq7.w1(this.a).r4.N3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(b03.r(this.a).i0);
            this.e2.putAll(b03.r(this.a).k0);
            this.f2.addAll(b03.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String M0;
        if (this.R1 == 4) {
            M0 = qo6.H(',', "UserSelectorLimit", X0());
        } else {
            M0 = qo6.M0(2131753227, null);
        }
        krd krdVar = this.K0;
        uz0 uz0Var = this.c;
        new x51(uz0Var, krdVar).Q(2131623982, 36, M0).k(true);
        try {
            uz0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        ew7 ew7Var = this.S1;
        boolean z2 = false;
        ew7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) qo6.M0(2131752566, null));
        } else if (hashSet.size() == 0) {
            if (qo6.a0) {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) qo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749350, "GiftPremiumProceedBtn"));
        }
        ew7Var.c(hashSet.size(), true);
        ew7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        ew7Var.setEnabled(z2);
    }

    public final void b1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gge.b1(boolean, boolean):void");
    }

    public final void c1(boolean z, boolean z2) {
        int U;
        int U2;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i2 >= oo9Var.getChildCount()) {
                break;
            }
            View childAt = oo9Var.getChildAt(i2);
            if ((childAt instanceof jla) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.Z1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    jla jlaVar = (jla) childAt;
                    jlaVar.c(((rka) arrayList.get(U2)).j, z);
                    jlaVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.i2.m(0, i);
            ska skaVar = this.i2;
            skaVar.m(i3, skaVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V2) {
            dismiss();
        } else if (i == e38.N) {
            an.h3(new age(this, (byte) 0));
        } else if (i == e38.U0) {
            an.h3(new age(this, (byte) 7));
        } else if (i == e38.G0) {
            an.h3(new age(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        an.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        oo9 oo9Var = this.m1;
        if (oo9Var != null) {
            for (int i = 0; i < oo9Var.getChildCount(); i++) {
                try {
                    oo9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.V2);
        e38.f(this.a).b(this, e38.G0);
        e38.f(this.a).b(this, e38.N);
        e38.f(this.a).b(this, e38.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.V2);
        e38.f(this.a).n(this, e38.G0);
        e38.f(this.a).n(this, e38.N);
        e38.f(this.a).n(this, e38.U0);
    }
}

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
public final class toc extends sz0 implements tw7 {
    public final byte O1;
    public final dq7 P1;
    public final cq7 Q1;
    public final g19 R1;
    public final bq7 S1;
    public final yi2 T1;
    public final is0 U1;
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
    public jda f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ej2 k2;
    public final uva l2;
    public int m2;
    public wc5 n2;
    public final HashSet o2;
    public vpc p2;

    public toc(Activity activity, int i, m83 m83Var) {
        super((Context) activity, (e) null, true, false, (k0c) m83Var);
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
        this.g2 = bm.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new uva(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = p0c.b5;
        H(i2);
        this.r = false;
        this.O1 = (byte) 4;
        jda jdaVar = this.f2;
        if (jdaVar != null) {
            jdaVar.y = true;
        }
        bq7 bq7Var = new bq7(getContext(), m83Var, (byte) 1);
        this.S1 = bq7Var;
        bq7Var.setOnCloseClickListener(new noc(this, (byte) 10));
        bq7Var.setText(F0());
        bq7Var.setCloseImageVisible(false);
        bq7Var.f.c(false, 0.0f);
        this.k2 = new ej2(this, (byte) 4);
        cq7 cq7Var = new cq7(this, getContext(), m83Var, (byte) 1);
        this.Q1 = cq7Var;
        r1c.h(i2, m83Var, cq7Var);
        cq7Var.setOnSearchTextChange(new ooc(this, (byte) 1));
        hashSet.isEmpty();
        cq7Var.b.s(wi6.M0(2131745426, null), false);
        g19 g19Var = new g19((byte) 16, getContext(), this);
        this.R1 = g19Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(bq7Var, 0, n6f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(cq7Var, n6f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(g19Var, n6f.f(1.0f, -1, 55, i5, 0, i5, 0));
        is0 is0Var = new is0(getContext(), m83Var, (bi9) null);
        this.U1 = is0Var;
        is0Var.setClickable(true);
        is0Var.setOrientation(1);
        is0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        r1c.h(i2, m83Var, is0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = p0c.c6;
        tx9 W = p0c.W(p0c.u0(i6, this.H0), 6, 6);
        n1c M = r1c.M(i6);
        linearLayout.setBackground(W);
        r1c.j(linearLayout, W, null, M, m83Var);
        yi2 yi2Var = new yi2(24, m83Var, activity);
        this.T1 = yi2Var;
        yi2Var.b(p0c.xi, p0c.d7, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, n6f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        r1c.X(textView, p0c.d5, m83Var);
        xu2.p(14.0f, 1, 2131751781, textView, null);
        linearLayout.addView(textView, n6f.t(-2, -2, 16, 9, 0, 0, 0));
        bdf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final toc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yi2 yi2Var2;
                byte b = r2;
                toc tocVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        tocVar.T1.a(!yi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = tocVar.O1;
                        ArrayList arrayList3 = tocVar.h2;
                        HashSet hashSet2 = tocVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tocVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.x1(tocVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        vpc vpcVar = tocVar.p2;
                                        if (vpcVar != null) {
                                            yi2 yi2Var3 = tocVar.T1;
                                            vpcVar.a(Boolean.valueOf((yi2Var3 == null || !yi2Var3.a.q) ? false : false), hashSet2);
                                            tocVar.p2 = null;
                                        }
                                        tocVar.dismiss();
                                        return;
                                    }
                                    List d = vo0.d(vo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (moc.b(j)) {
                                            o40.w(wi6.a0(null, null, 2131743219, qi3.s(j)), new j41(tocVar.c, tocVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        a45 a45Var = new a45(tocVar.getContext(), tocVar.a, j, d, new ooc(tocVar, (byte) 0));
                                        a45Var.W0(false);
                                        a45Var.show();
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
        is0Var.addView(linearLayout, n6f.t(-2, -2, 17, 0, 0, 0, 8));
        dq7 dq7Var = new dq7(this, getContext(), m83Var, (byte) 1);
        this.P1 = dq7Var;
        is0Var.setAlpha(0.0f);
        is0Var.setVisibility(8);
        dq7Var.setOnClickListener(new View.OnClickListener(this) {
            public final toc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yi2 yi2Var2;
                byte b = r2;
                toc tocVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        tocVar.T1.a(!yi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = tocVar.O1;
                        ArrayList arrayList3 = tocVar.h2;
                        HashSet hashSet2 = tocVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tocVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.x1(tocVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        vpc vpcVar = tocVar.p2;
                                        if (vpcVar != null) {
                                            yi2 yi2Var3 = tocVar.T1;
                                            vpcVar.a(Boolean.valueOf((yi2Var3 == null || !yi2Var3.a.q) ? false : false), hashSet2);
                                            tocVar.p2 = null;
                                        }
                                        tocVar.dismiss();
                                        return;
                                    }
                                    List d = vo0.d(vo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (moc.b(j)) {
                                            o40.w(wi6.a0(null, null, 2131743219, qi3.s(j)), new j41(tocVar.c, tocVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        a45 a45Var = new a45(tocVar.getContext(), tocVar.a, j, d, new ooc(tocVar, (byte) 0));
                                        a45Var.W0(false);
                                        a45Var.show();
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
        is0Var.addView(dq7Var, n6f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(is0Var, n6f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, n6f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        jda jdaVar2 = this.f2;
        bi9 bi9Var = this.j1;
        jdaVar2.n = arrayList;
        jdaVar2.f = bi9Var;
        int i9 = this.s0;
        bi9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.l(new kab(this, (byte) 10));
        this.j1.setOnItemClickListener(new soc(this, m83Var, i));
        this.j1.setOnItemLongClickListener(new soc(this));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.j1.setItemAnimator(qe3Var);
        this.j1.i(new ks(this, (byte) 12));
        cq7Var.setText("");
        cq7Var.d.b(false);
        cq7Var.b(false, hashSet, new noc(this, (byte) 11), null);
        bq7Var.setText(F0());
        oz0 oz0Var = this.k1;
        if (oz0Var != null) {
            oz0Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(uz6.e0(this.a).j1);
        }
        c1(false, true);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jda jdaVar = new jda(this.H0, getContext(), false);
        this.f2 = jdaVar;
        jdaVar.s = true;
        return jdaVar;
    }

    @Override
    public final void E() {
        super.E();
        bm.r(this.l2);
    }

    @Override
    public final CharSequence F0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return wi6.M0(2131749301, null);
                    }
                    return wi6.M0(2131742898, null);
                }
            } else {
                return wi6.M0(2131749308, null);
            }
        }
        return wi6.M0(2131749302, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        bq7 bq7Var = this.S1;
        bq7Var.setTranslationY(max);
        float translationY = bq7Var.getTranslationY() + bq7Var.getMeasuredHeight();
        cq7 cq7Var = this.Q1;
        cq7Var.setTranslationY(translationY);
        float translationY2 = cq7Var.getTranslationY() + cq7Var.getMeasuredHeight();
        g19 g19Var = this.R1;
        g19Var.setTranslationY(translationY2);
        int measuredHeight = cq7Var.getMeasuredHeight() + bq7Var.getMeasuredHeight();
        this.j1.setTranslationY((g19Var.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                bm.h3(new noc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            bm.h3(new noc(this, (byte) 3), 10L);
        }
    }

    public final void V0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            bm.r(this.l2);
            b1(true, true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    public final ida W0(ida idaVar) {
        TLRPC.User user = idaVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return idaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final toc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    toc tocVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = tocVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            vpc vpcVar = tocVar.p2;
                            if (vpcVar != null) {
                                vpcVar.a(Boolean.FALSE, hashSet);
                                tocVar.p2 = null;
                            }
                            tocVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = tocVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            vpc vpcVar2 = tocVar.p2;
                            if (vpcVar2 != null) {
                                vpcVar2.a(Boolean.TRUE, hashSet2);
                                tocVar.p2 = null;
                            }
                            tocVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final toc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    toc tocVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = tocVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            vpc vpcVar = tocVar.p2;
                            if (vpcVar != null) {
                                vpcVar.a(Boolean.FALSE, hashSet);
                                tocVar.p2 = null;
                            }
                            tocVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = tocVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            vpc vpcVar2 = tocVar.p2;
                            if (vpcVar2 != null) {
                                vpcVar2.a(Boolean.TRUE, hashSet2);
                                tocVar.p2 = null;
                            }
                            tocVar.dismiss();
                            return;
                    }
                }
            };
            idaVar.n = r2;
            idaVar.o = r3;
            return idaVar;
        }
        idaVar.m = new sub(this, user, (byte) 13);
        return idaVar;
    }

    public final int X0() {
        if (this.O1 == 4) {
            return Math.max(0, (pk7.u1(this.a).n4.L3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(yx2.r(this.a).f0);
            this.b2.putAll(yx2.r(this.a).h0);
            this.c2.addAll(yx2.r(this.a).i0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String M0;
        if (this.O1 == 4) {
            M0 = wi6.H(',', "UserSelectorLimit", X0());
        } else {
            M0 = wi6.M0(2131753259, null);
        }
        k0c k0cVar = this.H0;
        iy0 iy0Var = this.c;
        new j41(iy0Var, k0cVar).Q(2131623982, 36, M0).k(true);
        try {
            iy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        dq7 dq7Var = this.P1;
        boolean z2 = false;
        dq7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131752598, null));
        } else if (hashSet.size() == 0) {
            if (wi6.a0) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131749393, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) wi6.M0(2131749393, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131749380, "GiftPremiumProceedBtn"));
        }
        dq7Var.c(hashSet.size(), true);
        dq7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        dq7Var.setEnabled(z2);
    }

    public final void b1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toc.b1(boolean, boolean):void");
    }

    public final void c1(boolean z, boolean z2) {
        int U;
        int U2;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i2 >= bi9Var.getChildCount()) {
                break;
            }
            View childAt = bi9Var.getChildAt(i2);
            if ((childAt instanceof aea) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    aea aeaVar = (aea) childAt;
                    aeaVar.c(((ida) arrayList.get(U2)).j, z);
                    aeaVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            jda jdaVar = this.f2;
            jdaVar.m(i3, jdaVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V2) {
            dismiss();
        } else if (i == xw7.N) {
            bm.g3(new noc(this, (byte) 0));
        } else if (i == xw7.U0) {
            bm.g3(new noc(this, (byte) 7));
        } else if (i == xw7.G0) {
            bm.g3(new noc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        bm.x1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        bi9 bi9Var = this.j1;
        if (bi9Var != null) {
            for (int i = 0; i < bi9Var.getChildCount(); i++) {
                try {
                    bi9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.V2);
        xw7.f(this.a).b(this, xw7.G0);
        xw7.f(this.a).b(this, xw7.N);
        xw7.f(this.a).b(this, xw7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.V2);
        xw7.f(this.a).n(this, xw7.G0);
        xw7.f(this.a).n(this, xw7.N);
        xw7.f(this.a).n(this, xw7.U0);
    }
}

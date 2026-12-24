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
public final class bxc extends k11 implements f38 {
    public final byte R1;
    public final iw7 S1;
    public final hw7 T1;
    public final x79 U1;
    public final gw7 V1;
    public final fl2 W1;
    public final au0 X1;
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
    public ala i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public kl2 n2;
    public final l3b o2;
    public int p2;
    public ni5 q2;
    public final HashSet r2;
    public dyc s2;

    public bxc(Activity activity, int i, bb3 bb3Var) {
        super((Context) activity, (e) null, true, false, (h8c) bb3Var);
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
        this.j2 = cn.M(120.0f);
        this.k2 = new ArrayList();
        this.l2 = false;
        this.o2 = new l3b(this, (byte) 12);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = l8c.b5;
        H(i2);
        this.r = false;
        this.R1 = (byte) 4;
        ala alaVar = this.i2;
        if (alaVar != null) {
            alaVar.y = true;
        }
        gw7 gw7Var = new gw7(getContext(), bb3Var, (byte) 1);
        this.V1 = gw7Var;
        gw7Var.setOnCloseClickListener(new vwc(this, (byte) 10));
        gw7Var.setText(F0());
        gw7Var.setCloseImageVisible(false);
        gw7Var.f.c(false, 0.0f);
        this.n2 = new kl2(this, (byte) 4);
        hw7 hw7Var = new hw7(this, getContext(), bb3Var, (byte) 1);
        this.T1 = hw7Var;
        n9c.h(i2, bb3Var, hw7Var);
        hw7Var.setOnSearchTextChange(new wwc(this, (byte) 1));
        hashSet.isEmpty();
        hw7Var.b.s(xo6.M0(2131745395, null), false);
        x79 x79Var = new x79((byte) 16, getContext(), this);
        this.U1 = x79Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(gw7Var, 0, mgf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(hw7Var, mgf.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(x79Var, mgf.f(1.0f, -1, 55, i5, 0, i5, 0));
        au0 au0Var = new au0(getContext(), bb3Var, (uo9) null);
        this.X1 = au0Var;
        au0Var.setClickable(true);
        au0Var.setOrientation(1);
        au0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        n9c.h(i2, bb3Var, au0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = l8c.c6;
        l4a W = l8c.W(l8c.u0(i6, this.K0), 6, 6);
        j9c M = n9c.M(i6);
        linearLayout.setBackground(W);
        n9c.j(linearLayout, W, null, M, bb3Var);
        fl2 fl2Var = new fl2(24, bb3Var, activity);
        this.W1 = fl2Var;
        fl2Var.b(l8c.xi, l8c.d7, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(false, false);
        fl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(fl2Var, mgf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        n9c.X(textView, l8c.d5, bb3Var);
        ax2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, mgf.t(-2, -2, 16, 9, 0, 0, 0));
        anf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final bxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                fl2 fl2Var2;
                byte b = r2;
                bxc bxcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        bxcVar.W1.a(!fl2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = bxcVar.R1;
                        ArrayList arrayList3 = bxcVar.k2;
                        HashSet hashSet2 = bxcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : bxcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(bxcVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        dyc dycVar = bxcVar.s2;
                                        if (dycVar != null) {
                                            fl2 fl2Var3 = bxcVar.W1;
                                            dycVar.a(Boolean.valueOf((fl2Var3 == null || !fl2Var3.a.q) ? false : false), hashSet2);
                                            bxcVar.s2 = null;
                                        }
                                        bxcVar.dismiss();
                                        return;
                                    }
                                    List d = nq0.d(nq0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (uwc.b(j)) {
                                            y50.w(xo6.a0(null, null, 2131743188, km3.s(j)), new d61(bxcVar.c, bxcVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        c95 c95Var = new c95(bxcVar.getContext(), bxcVar.a, j, d, new wwc(bxcVar, (byte) 0));
                                        c95Var.W0(false);
                                        c95Var.show();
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
        au0Var.addView(linearLayout, mgf.t(-2, -2, 17, 0, 0, 0, 8));
        iw7 iw7Var = new iw7(this, getContext(), bb3Var, (byte) 1);
        this.S1 = iw7Var;
        au0Var.setAlpha(0.0f);
        au0Var.setVisibility(8);
        iw7Var.setOnClickListener(new View.OnClickListener(this) {
            public final bxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                fl2 fl2Var2;
                byte b = r2;
                bxc bxcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        bxcVar.W1.a(!fl2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = bxcVar.R1;
                        ArrayList arrayList3 = bxcVar.k2;
                        HashSet hashSet2 = bxcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : bxcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(bxcVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        dyc dycVar = bxcVar.s2;
                                        if (dycVar != null) {
                                            fl2 fl2Var3 = bxcVar.W1;
                                            dycVar.a(Boolean.valueOf((fl2Var3 == null || !fl2Var3.a.q) ? false : false), hashSet2);
                                            bxcVar.s2 = null;
                                        }
                                        bxcVar.dismiss();
                                        return;
                                    }
                                    List d = nq0.d(nq0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (uwc.b(j)) {
                                            y50.w(xo6.a0(null, null, 2131743188, km3.s(j)), new d61(bxcVar.c, bxcVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        c95 c95Var = new c95(bxcVar.getContext(), bxcVar.a, j, d, new wwc(bxcVar, (byte) 0));
                                        c95Var.W0(false);
                                        c95Var.show();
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
        au0Var.addView(iw7Var, mgf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(au0Var, mgf.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, mgf.f(300.0f, -1, 87, i8, 0, i8, cn.M(68.0f)));
        ala alaVar2 = this.i2;
        uo9 uo9Var = this.m1;
        alaVar2.n = arrayList;
        alaVar2.f = uo9Var;
        int i9 = this.v0;
        uo9Var.setPadding(i9, 0, i9, cn.M(60.0f));
        this.m1.l(new ucb(this, (byte) 11));
        this.m1.setOnItemClickListener(new axc(this, bb3Var, i));
        this.m1.setOnItemLongClickListener(new axc(this));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.m1.setItemAnimator(th3Var);
        this.m1.i(new mt(this, (byte) 12));
        hw7Var.setText("");
        hw7Var.d.b(false);
        hw7Var.b(false, hashSet, new vwc(this, (byte) 11), null);
        gw7Var.setText(F0());
        g11 g11Var = this.n1;
        if (g11Var != null) {
            g11Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(x57.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        ala alaVar = new ala(this.K0, getContext(), false);
        this.i2 = alaVar;
        alaVar.s = true;
        return alaVar;
    }

    @Override
    public final void D() {
        super.D();
        cn.r(this.o2);
    }

    @Override
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return xo6.M0(2131749268, null);
                    }
                    return xo6.M0(2131742867, null);
                }
            } else {
                return xo6.M0(2131749275, null);
            }
        }
        return xo6.M0(2131749269, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, cn.m - cn.M(8.0f)) + cn.M(8.0f);
        gw7 gw7Var = this.V1;
        gw7Var.setTranslationY(max);
        float translationY = gw7Var.getTranslationY() + gw7Var.getMeasuredHeight();
        hw7 hw7Var = this.T1;
        hw7Var.setTranslationY(translationY);
        float translationY2 = hw7Var.getTranslationY() + hw7Var.getMeasuredHeight();
        x79 x79Var = this.U1;
        x79Var.setTranslationY(translationY2);
        int measuredHeight = hw7Var.getMeasuredHeight() + gw7Var.getMeasuredHeight();
        this.m1.setTranslationY((x79Var.getMeasuredHeight() + measuredHeight) - cn.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (this.a2.isEmpty() && (b = this.R1) != 1 && b != 2 && b != 4) {
            if (this.l2) {
                this.l2 = false;
                cn.h3(new vwc(this, (byte) 4), 10L);
            }
        } else if (!this.l2) {
            this.l2 = true;
            cn.h3(new vwc(this, (byte) 3), 10L);
        }
    }

    public final void V0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.T1.setText("");
            cn.r(this.o2);
            b1(true, true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    public final zka W0(zka zkaVar) {
        TLRPC.User user = zkaVar.c;
        if (this.R1 == 4) {
            if (user == null) {
                return zkaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final bxc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    bxc bxcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = bxcVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            dyc dycVar = bxcVar.s2;
                            if (dycVar != null) {
                                dycVar.a(Boolean.FALSE, hashSet);
                                bxcVar.s2 = null;
                            }
                            bxcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = bxcVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            dyc dycVar2 = bxcVar.s2;
                            if (dycVar2 != null) {
                                dycVar2.a(Boolean.TRUE, hashSet2);
                                bxcVar.s2 = null;
                            }
                            bxcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final bxc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    bxc bxcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = bxcVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            dyc dycVar = bxcVar.s2;
                            if (dycVar != null) {
                                dycVar.a(Boolean.FALSE, hashSet);
                                bxcVar.s2 = null;
                            }
                            bxcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = bxcVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            dyc dycVar2 = bxcVar.s2;
                            if (dycVar2 != null) {
                                dycVar2.a(Boolean.TRUE, hashSet2);
                                bxcVar.s2 = null;
                            }
                            bxcVar.dismiss();
                            return;
                    }
                }
            };
            zkaVar.n = r2;
            zkaVar.o = r3;
            return zkaVar;
        }
        zkaVar.m = new o2c(this, user, (byte) 13);
        return zkaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (pq7.v1(this.a).r4.L3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(j03.r(this.a).i0);
            this.e2.putAll(j03.r(this.a).k0);
            this.f2.addAll(j03.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String M0;
        if (this.R1 == 4) {
            M0 = xo6.H(',', "UserSelectorLimit", X0());
        } else {
            M0 = xo6.M0(2131753227, null);
        }
        h8c h8cVar = this.K0;
        zz0 zz0Var = this.c;
        new d61(zz0Var, h8cVar).Q(2131623982, 36, M0).k(true);
        try {
            zz0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        iw7 iw7Var = this.S1;
        boolean z2 = false;
        iw7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131752566, null));
        } else if (hashSet.size() == 0) {
            if (xo6.a0) {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131749360, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) xo6.M0(2131749360, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131749347, "GiftPremiumProceedBtn"));
        }
        iw7Var.c(hashSet.size(), true);
        iw7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        iw7Var.setEnabled(z2);
    }

    public final void b1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxc.b1(boolean, boolean):void");
    }

    public final void c1(boolean z, boolean z2) {
        int U;
        int U2;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i2 >= uo9Var.getChildCount()) {
                break;
            }
            View childAt = uo9Var.getChildAt(i2);
            if ((childAt instanceof rla) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.Z1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    rla rlaVar = (rla) childAt;
                    rlaVar.c(((zka) arrayList.get(U2)).j, z);
                    rlaVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.i2.m(0, i);
            ala alaVar = this.i2;
            alaVar.m(i3, alaVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V2) {
            dismiss();
        } else if (i == j38.N) {
            cn.g3(new vwc(this, (byte) 0));
        } else if (i == j38.U0) {
            cn.g3(new vwc(this, (byte) 7));
        } else if (i == j38.G0) {
            cn.g3(new vwc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        cn.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        uo9 uo9Var = this.m1;
        if (uo9Var != null) {
            for (int i = 0; i < uo9Var.getChildCount(); i++) {
                try {
                    uo9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.V2);
        j38.f(this.a).b(this, j38.G0);
        j38.f(this.a).b(this, j38.N);
        j38.f(this.a).b(this, j38.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.V2);
        j38.f(this.a).n(this, j38.G0);
        j38.f(this.a).n(this, j38.N);
        j38.f(this.a).n(this, j38.U0);
    }
}

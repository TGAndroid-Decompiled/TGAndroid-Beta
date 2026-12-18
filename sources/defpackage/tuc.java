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
public final class tuc extends k01 implements r18 {
    public final byte R1;
    public final wu7 S1;
    public final vu7 T1;
    public final l69 U1;
    public final uu7 V1;
    public final ck2 W1;
    public final at0 X1;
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
    public hja i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public hk2 n2;
    public final x1b o2;
    public int p2;
    public gh5 q2;
    public final HashSet r2;
    public rvc s2;

    public tuc(Activity activity, int i, x93 x93Var) {
        super(activity, null, true, false, x93Var);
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
        this.j2 = cm.M(120.0f);
        this.k2 = new ArrayList();
        this.l2 = false;
        this.o2 = new x1b(this, (byte) 11);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = j6c.b5;
        G(i2);
        this.r = false;
        this.R1 = (byte) 4;
        hja hjaVar = this.i2;
        if (hjaVar != null) {
            hjaVar.y = true;
        }
        uu7 uu7Var = new uu7(getContext(), x93Var, (byte) 1);
        this.V1 = uu7Var;
        uu7Var.setOnCloseClickListener(new nuc(this, (byte) 10));
        uu7Var.setText(E0());
        uu7Var.setCloseImageVisible(false);
        uu7Var.f.c(false, 0.0f);
        this.n2 = new hk2(this, (byte) 4);
        vu7 vu7Var = new vu7(this, getContext(), x93Var, (byte) 1);
        this.T1 = vu7Var;
        m7c.h(i2, x93Var, vu7Var);
        vu7Var.setOnSearchTextChange(new ouc(this, (byte) 1));
        hashSet.isEmpty();
        vu7Var.b.s(on6.M0(2131745440, null), false);
        l69 l69Var = new l69((byte) 16, getContext(), this);
        this.U1 = l69Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(uu7Var, 0, zdf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(vu7Var, zdf.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(l69Var, zdf.f(1.0f, -1, 55, i5, 0, i5, 0));
        at0 at0Var = new at0(getContext(), x93Var, (bn9) null);
        this.X1 = at0Var;
        at0Var.setClickable(true);
        at0Var.setOrientation(1);
        at0Var.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(10.0f));
        m7c.h(i2, x93Var, at0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cm.M(12.0f), cm.M(4.0f), cm.M(12.0f), cm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = j6c.c6;
        w2a V = j6c.V(j6c.u0(i6, this.K0), 6, 6);
        i7c M = m7c.M(i6);
        linearLayout.setBackground(V);
        m7c.j(linearLayout, V, null, M, x93Var);
        ck2 ck2Var = new ck2(24, x93Var, activity);
        this.W1 = ck2Var;
        ck2Var.b(j6c.xi, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(false, false);
        ck2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        m7c.X(textView, j6c.d5, x93Var);
        xv2.q(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        nkf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final tuc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ck2 ck2Var2;
                byte b = r2;
                tuc tucVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        tucVar.W1.a(!ck2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = tucVar.R1;
                        ArrayList arrayList3 = tucVar.k2;
                        HashSet hashSet2 = tucVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tucVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cm.w1(tucVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        rvc rvcVar = tucVar.s2;
                                        if (rvcVar != null) {
                                            ck2 ck2Var3 = tucVar.W1;
                                            rvcVar.a(Boolean.valueOf((ck2Var3 == null || !ck2Var3.a.q) ? false : false), hashSet2);
                                            tucVar.s2 = null;
                                        }
                                        tucVar.dismiss();
                                        return;
                                    }
                                    List d = np0.d(np0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (muc.b(j)) {
                                            y40.w(on6.a0(null, null, 2131743264, gl3.s(j)), new d51(tucVar.c, tucVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        u75 u75Var = new u75(tucVar.getContext(), tucVar.a, j, d, new ouc(tucVar, (byte) 0));
                                        u75Var.V0(false);
                                        u75Var.show();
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
        at0Var.addView(linearLayout, zdf.t(-2, -2, 17, 0, 0, 0, 8));
        wu7 wu7Var = new wu7(this, getContext(), x93Var, (byte) 1);
        this.S1 = wu7Var;
        at0Var.setAlpha(0.0f);
        at0Var.setVisibility(8);
        wu7Var.setOnClickListener(new View.OnClickListener(this) {
            public final tuc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ck2 ck2Var2;
                byte b = r2;
                tuc tucVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        tucVar.W1.a(!ck2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = tucVar.R1;
                        ArrayList arrayList3 = tucVar.k2;
                        HashSet hashSet2 = tucVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : tucVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cm.w1(tucVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        rvc rvcVar = tucVar.s2;
                                        if (rvcVar != null) {
                                            ck2 ck2Var3 = tucVar.W1;
                                            rvcVar.a(Boolean.valueOf((ck2Var3 == null || !ck2Var3.a.q) ? false : false), hashSet2);
                                            tucVar.s2 = null;
                                        }
                                        tucVar.dismiss();
                                        return;
                                    }
                                    List d = np0.d(np0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (muc.b(j)) {
                                            y40.w(on6.a0(null, null, 2131743264, gl3.s(j)), new d51(tucVar.c, tucVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        u75 u75Var = new u75(tucVar.getContext(), tucVar.a, j, d, new ouc(tucVar, (byte) 0));
                                        u75Var.V0(false);
                                        u75Var.show();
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
        at0Var.addView(wu7Var, zdf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(at0Var, zdf.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, zdf.f(300.0f, -1, 87, i8, 0, i8, cm.M(68.0f)));
        hja hjaVar2 = this.i2;
        bn9 bn9Var = this.m1;
        hjaVar2.n = arrayList;
        hjaVar2.f = bn9Var;
        int i9 = this.v0;
        bn9Var.setPadding(i9, 0, i9, cm.M(60.0f));
        this.m1.l(new kgb(this, (byte) 10));
        this.m1.setOnItemClickListener(new suc(this, x93Var, i));
        this.m1.setOnItemLongClickListener(new suc(this));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.m1.setItemAnimator(pg3Var);
        this.m1.i(new ls(this, (byte) 12));
        vu7Var.setText("");
        vu7Var.d.b(false);
        vu7Var.b(false, hashSet, new nuc(this, (byte) 11), null);
        uu7Var.setText(E0());
        g01 g01Var = this.n1;
        if (g01Var != null) {
            g01Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(l47.d0(this.a).m1);
        }
        b1(false, true);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        hja hjaVar = new hja(this.K0, getContext(), false);
        this.i2 = hjaVar;
        hjaVar.s = true;
        return hjaVar;
    }

    @Override
    public final void C() {
        super.C();
        cm.r(this.o2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.R1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return on6.M0(2131749314, null);
                    }
                    return on6.M0(2131742943, null);
                }
            } else {
                return on6.M0(2131749321, null);
            }
        }
        return on6.M0(2131749315, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, cm.m - cm.M(8.0f)) + cm.M(8.0f);
        uu7 uu7Var = this.V1;
        uu7Var.setTranslationY(max);
        float translationY = uu7Var.getTranslationY() + uu7Var.getMeasuredHeight();
        vu7 vu7Var = this.T1;
        vu7Var.setTranslationY(translationY);
        float translationY2 = vu7Var.getTranslationY() + vu7Var.getMeasuredHeight();
        l69 l69Var = this.U1;
        l69Var.setTranslationY(translationY2);
        int measuredHeight = vu7Var.getMeasuredHeight() + uu7Var.getMeasuredHeight();
        this.m1.setTranslationY((l69Var.getMeasuredHeight() + measuredHeight) - cm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.a2.isEmpty() && (b = this.R1) != 1 && b != 2 && b != 4) {
            if (this.l2) {
                this.l2 = false;
                cm.g3(new nuc(this, (byte) 4), 10L);
            }
        } else if (!this.l2) {
            this.l2 = true;
            cm.g3(new nuc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.T1.setText("");
            cm.r(this.o2);
            a1(true, true);
        }
    }

    @Override
    public final void V(Configuration configuration) {
        a1(false, true);
    }

    public final gja V0(gja gjaVar) {
        TLRPC.User user = gjaVar.c;
        if (this.R1 == 4) {
            if (user == null) {
                return gjaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final tuc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    tuc tucVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = tucVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            rvc rvcVar = tucVar.s2;
                            if (rvcVar != null) {
                                rvcVar.a(Boolean.FALSE, hashSet);
                                tucVar.s2 = null;
                            }
                            tucVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = tucVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            rvc rvcVar2 = tucVar.s2;
                            if (rvcVar2 != null) {
                                rvcVar2.a(Boolean.TRUE, hashSet2);
                                tucVar.s2 = null;
                            }
                            tucVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final tuc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    tuc tucVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = tucVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            rvc rvcVar = tucVar.s2;
                            if (rvcVar != null) {
                                rvcVar.a(Boolean.FALSE, hashSet);
                                tucVar.s2 = null;
                            }
                            tucVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = tucVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            rvc rvcVar2 = tucVar.s2;
                            if (rvcVar2 != null) {
                                rvcVar2.a(Boolean.TRUE, hashSet2);
                                tucVar.s2 = null;
                            }
                            tucVar.dismiss();
                            return;
                    }
                }
            };
            gjaVar.n = r2;
            gjaVar.o = r3;
            return gjaVar;
        }
        gjaVar.m = new n0c(this, user, (byte) 13);
        return gjaVar;
    }

    public final int W0() {
        if (this.R1 == 4) {
            return Math.max(0, (ep7.s1(this.a).q4.G3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(gz2.r(this.a).i0);
            this.e2.putAll(gz2.r(this.a).k0);
            this.f2.addAll(gz2.r(this.a).l0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.R1 == 4) {
            M0 = on6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = on6.M0(2131753259, null);
        }
        f6c f6cVar = this.K0;
        az0 az0Var = this.c;
        new d51(az0Var, f6cVar).Q(2131623982, 36, M0).k(true);
        try {
            az0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        wu7 wu7Var = this.S1;
        boolean z2 = false;
        wu7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131752598, null));
        } else if (hashSet.size() == 0) {
            if (on6.a0) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131749406, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) on6.M0(2131749406, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) on6.M0(2131749393, "GiftPremiumProceedBtn"));
        }
        wu7Var.c(hashSet.size(), true);
        wu7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        wu7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tuc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int U;
        int U2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i2 >= bn9Var.getChildCount()) {
                break;
            }
            View childAt = bn9Var.getChildAt(i2);
            if ((childAt instanceof yja) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.Z1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    yja yjaVar = (yja) childAt;
                    yjaVar.c(((gja) arrayList.get(U2)).j, z);
                    yjaVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.i2.m(0, i);
            hja hjaVar = this.i2;
            hjaVar.m(i3, hjaVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V2) {
            dismiss();
        } else if (i == v18.N) {
            cm.f3(new nuc(this, (byte) 0));
        } else if (i == v18.U0) {
            cm.f3(new nuc(this, (byte) 7));
        } else if (i == v18.G0) {
            cm.f3(new nuc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        cm.w1(this.T1.getEditText());
        super.dismiss();
    }

    @Override
    public final void k0() {
        super.k0();
        bn9 bn9Var = this.m1;
        if (bn9Var != null) {
            for (int i = 0; i < bn9Var.getChildCount(); i++) {
                try {
                    bn9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.V2);
        v18.f(this.a).b(this, v18.G0);
        v18.f(this.a).b(this, v18.N);
        v18.f(this.a).b(this, v18.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.V2);
        v18.f(this.a).n(this, v18.G0);
        v18.f(this.a).n(this, v18.N);
        v18.f(this.a).n(this, v18.U0);
    }
}

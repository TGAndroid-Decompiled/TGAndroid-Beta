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
public final class pjc extends rz0 implements ut7 {
    public final byte O1;
    public final gn7 P1;
    public final fn7 Q1;
    public final ox8 R1;
    public final en7 S1;
    public final ii2 T1;
    public final gs0 U1;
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
    public q9a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public oi2 k2;
    public final jra l2;
    public int m2;
    public ga5 n2;
    public final HashSet o2;
    public fkc p2;

    public pjc(Activity activity, int i, a83 a83Var) {
        super(activity, null, true, false, a83Var);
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
        this.g2 = ul.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new jra(this, (byte) 11);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = svb.h5;
        H(i2);
        this.r = false;
        this.O1 = (byte) 4;
        q9a q9aVar = this.f2;
        if (q9aVar != null) {
            q9aVar.y = true;
        }
        en7 en7Var = new en7(getContext(), a83Var, (byte) 1);
        this.S1 = en7Var;
        en7Var.setOnCloseClickListener(new jjc(this, (byte) 10));
        en7Var.setText(E0());
        en7Var.setCloseImageVisible(false);
        en7Var.f.c(false, 0.0f);
        this.k2 = new oi2(this, (byte) 4);
        fn7 fn7Var = new fn7(this, getContext(), a83Var, (byte) 1);
        this.Q1 = fn7Var;
        qwb.h(i2, a83Var, fn7Var);
        fn7Var.setOnSearchTextChange(new kjc(this, (byte) 1));
        hashSet.isEmpty();
        fn7Var.b.s(fg6.M0(2131745509, null), false);
        ox8 ox8Var = new ox8((byte) 16, getContext(), this);
        this.R1 = ox8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(en7Var, 0, n0f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(fn7Var, n0f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(ox8Var, n0f.f(1.0f, -1, 55, i5, 0, i5, 0));
        gs0 gs0Var = new gs0(getContext(), a83Var, (ce9) null);
        this.U1 = gs0Var;
        gs0Var.setClickable(true);
        gs0Var.setOrientation(1);
        gs0Var.setPadding(ul.M(10.0f), ul.M(10.0f), ul.M(10.0f), ul.M(10.0f));
        qwb.h(i2, a83Var, gs0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(ul.M(12.0f), ul.M(4.0f), ul.M(12.0f), ul.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = svb.i6;
        kg0 Y = svb.Y(svb.w0(i6, this.H0), 6, 6);
        mwb M = qwb.M(i6);
        linearLayout.setBackground(Y);
        qwb.j(linearLayout, Y, null, M, a83Var);
        ii2 ii2Var = new ii2(24, a83Var, activity);
        this.T1 = ii2Var;
        ii2Var.b(svb.Di, svb.j7, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(false, false);
        ii2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ii2Var, n0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        qwb.X(textView, svb.j5, a83Var);
        gu2.q(14.0f, 1, 2131751783, textView, null);
        linearLayout.addView(textView, n0f.t(-2, -2, 16, 9, 0, 0, 0));
        b7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final pjc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ii2 ii2Var2;
                byte b = r2;
                pjc pjcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        pjcVar.T1.a(!ii2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = pjcVar.O1;
                        ArrayList arrayList3 = pjcVar.h2;
                        HashSet hashSet2 = pjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : pjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ul.v1(pjcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        fkc fkcVar = pjcVar.p2;
                                        if (fkcVar != null) {
                                            ii2 ii2Var3 = pjcVar.T1;
                                            fkcVar.a(Boolean.valueOf((ii2Var3 == null || !ii2Var3.a.q) ? false : false), hashSet2);
                                            pjcVar.p2 = null;
                                        }
                                        pjcVar.dismiss();
                                        return;
                                    }
                                    List d = ro0.d(ro0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (ijc.b(j)) {
                                            f10.v(fg6.a0(null, null, 2131743339, ai3.s(j)), new h41(pjcVar.c, pjcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        w15 w15Var = new w15(pjcVar.getContext(), pjcVar.a, j, d, new kjc(pjcVar, (byte) 0));
                                        w15Var.V0(false);
                                        w15Var.show();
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
        gs0Var.addView(linearLayout, n0f.t(-2, -2, 17, 0, 0, 0, 8));
        gn7 gn7Var = new gn7(this, getContext(), a83Var, (byte) 1);
        this.P1 = gn7Var;
        gs0Var.setAlpha(0.0f);
        gs0Var.setVisibility(8);
        gn7Var.setOnClickListener(new View.OnClickListener(this) {
            public final pjc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ii2 ii2Var2;
                byte b = r2;
                pjc pjcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        pjcVar.T1.a(!ii2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = pjcVar.O1;
                        ArrayList arrayList3 = pjcVar.h2;
                        HashSet hashSet2 = pjcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : pjcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ul.v1(pjcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        fkc fkcVar = pjcVar.p2;
                                        if (fkcVar != null) {
                                            ii2 ii2Var3 = pjcVar.T1;
                                            fkcVar.a(Boolean.valueOf((ii2Var3 == null || !ii2Var3.a.q) ? false : false), hashSet2);
                                            pjcVar.p2 = null;
                                        }
                                        pjcVar.dismiss();
                                        return;
                                    }
                                    List d = ro0.d(ro0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (ijc.b(j)) {
                                            f10.v(fg6.a0(null, null, 2131743339, ai3.s(j)), new h41(pjcVar.c, pjcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        w15 w15Var = new w15(pjcVar.getContext(), pjcVar.a, j, d, new kjc(pjcVar, (byte) 0));
                                        w15Var.V0(false);
                                        w15Var.show();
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
        gs0Var.addView(gn7Var, n0f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(gs0Var, n0f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, n0f.f(300.0f, -1, 87, i8, 0, i8, ul.M(68.0f)));
        q9a q9aVar2 = this.f2;
        ce9 ce9Var = this.j1;
        q9aVar2.n = arrayList;
        q9aVar2.f = ce9Var;
        int i9 = this.s0;
        ce9Var.setPadding(i9, 0, i9, ul.M(60.0f));
        this.j1.j(new y6b(this, (byte) 8));
        this.j1.setOnItemClickListener(new ojc(this, a83Var, i));
        this.j1.setOnItemLongClickListener(new ojc(this));
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.j1.setItemAnimator(ee3Var);
        this.j1.i(new cs(this, (byte) 10));
        fn7Var.setText("");
        fn7Var.d.b(false);
        fn7Var.b(false, hashSet, new jjc(this, (byte) 11), null);
        en7Var.setText(E0());
        nz0 nz0Var = this.k1;
        if (nz0Var != null) {
            nz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(yw6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        q9a q9aVar = new q9a(this.H0, getContext(), false);
        this.f2 = q9aVar;
        q9aVar.s = true;
        return q9aVar;
    }

    @Override
    public final void E() {
        super.E();
        ul.r(this.l2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return fg6.M0(2131749364, null);
                    }
                    return fg6.M0(2131743019, null);
                }
            } else {
                return fg6.M0(2131749371, null);
            }
        }
        return fg6.M0(2131749365, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, ul.m - ul.M(8.0f)) + ul.M(8.0f);
        en7 en7Var = this.S1;
        en7Var.setTranslationY(max);
        float translationY = en7Var.getTranslationY() + en7Var.getMeasuredHeight();
        fn7 fn7Var = this.Q1;
        fn7Var.setTranslationY(translationY);
        float translationY2 = fn7Var.getTranslationY() + fn7Var.getMeasuredHeight();
        ox8 ox8Var = this.R1;
        ox8Var.setTranslationY(translationY2);
        int measuredHeight = fn7Var.getMeasuredHeight() + en7Var.getMeasuredHeight();
        this.j1.setTranslationY((ox8Var.getMeasuredHeight() + measuredHeight) - ul.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                ul.f3(new jjc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            ul.f3(new jjc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            ul.r(this.l2);
            a1(true, true);
        }
    }

    public final p9a V0(p9a p9aVar) {
        TLRPC.User user = p9aVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return p9aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final pjc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    pjc pjcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = pjcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            fkc fkcVar = pjcVar.p2;
                            if (fkcVar != null) {
                                fkcVar.a(Boolean.FALSE, hashSet);
                                pjcVar.p2 = null;
                            }
                            pjcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = pjcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            fkc fkcVar2 = pjcVar.p2;
                            if (fkcVar2 != null) {
                                fkcVar2.a(Boolean.TRUE, hashSet2);
                                pjcVar.p2 = null;
                            }
                            pjcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final pjc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    pjc pjcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = pjcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            fkc fkcVar = pjcVar.p2;
                            if (fkcVar != null) {
                                fkcVar.a(Boolean.FALSE, hashSet);
                                pjcVar.p2 = null;
                            }
                            pjcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = pjcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            fkc fkcVar2 = pjcVar.p2;
                            if (fkcVar2 != null) {
                                fkcVar2.a(Boolean.TRUE, hashSet2);
                                pjcVar.p2 = null;
                            }
                            pjcVar.dismiss();
                            return;
                    }
                }
            };
            p9aVar.n = r2;
            p9aVar.o = r3;
            return p9aVar;
        }
        p9aVar.m = new vpb(this, user, (byte) 13);
        return p9aVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (qh7.s1(this.a).n4.H3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(nx2.r(this.a).f0);
            this.b2.putAll(nx2.r(this.a).h0);
            this.c2.addAll(nx2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = fg6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = fg6.M0(2131753258, null);
        }
        nvb nvbVar = this.H0;
        hy0 hy0Var = this.c;
        new h41(hy0Var, nvbVar).Q(2131623982, 36, M0).k(true);
        try {
            hy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        gn7 gn7Var = this.P1;
        boolean z2 = false;
        gn7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) fg6.M0(2131752597, null));
        } else if (hashSet.size() == 0) {
            if (fg6.a0) {
                spannableStringBuilder.append((CharSequence) fg6.M0(2131749456, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) fg6.M0(2131749456, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) fg6.M0(2131749443, "GiftPremiumProceedBtn"));
        }
        gn7Var.c(hashSet.size(), true);
        gn7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        gn7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pjc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int S;
        int S2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i2 >= ce9Var.getChildCount()) {
                break;
            }
            View childAt = ce9Var.getChildAt(i2);
            if ((childAt instanceof haa) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    haa haaVar = (haa) childAt;
                    haaVar.c(((p9a) arrayList.get(S2)).j, z);
                    haaVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            q9a q9aVar = this.f2;
            q9aVar.m(i3, q9aVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V2) {
            dismiss();
        } else if (i == yt7.N) {
            ul.e3(new jjc(this, (byte) 0));
        } else if (i == yt7.U0) {
            ul.e3(new jjc(this, (byte) 7));
        } else if (i == yt7.G0) {
            ul.e3(new jjc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        ul.v1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        ce9 ce9Var = this.j1;
        if (ce9Var != null) {
            for (int i = 0; i < ce9Var.getChildCount(); i++) {
                try {
                    ce9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.V2);
        yt7.f(this.a).b(this, yt7.G0);
        yt7.f(this.a).b(this, yt7.N);
        yt7.f(this.a).b(this, yt7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.a).n(this, yt7.V2);
        yt7.f(this.a).n(this, yt7.G0);
        yt7.f(this.a).n(this, yt7.N);
        yt7.f(this.a).n(this, yt7.U0);
    }
}

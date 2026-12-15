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
public final class dmc extends wz0 implements qv7 {
    public final byte O1;
    public final bp7 P1;
    public final ap7 Q1;
    public final sz8 R1;
    public final zo7 S1;
    public final yi2 T1;
    public final ms0 U1;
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
    public oba f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ej2 k2;
    public final dua l2;
    public int m2;
    public nc5 n2;
    public final HashSet o2;
    public vmc p2;

    public dmc(Activity activity, int i, r83 r83Var) {
        super(activity, null, true, false, r83Var);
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
        this.l2 = new dua(this, (byte) 11);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = gyb.b5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        oba obaVar = this.f2;
        if (obaVar != null) {
            obaVar.y = true;
        }
        zo7 zo7Var = new zo7(getContext(), r83Var, (byte) 1);
        this.S1 = zo7Var;
        zo7Var.setOnCloseClickListener(new xlc(this, (byte) 10));
        zo7Var.setText(E0());
        zo7Var.setCloseImageVisible(false);
        zo7Var.f.c(false, 0.0f);
        this.k2 = new ej2(this, (byte) 4);
        ap7 ap7Var = new ap7(this, getContext(), r83Var, (byte) 1);
        this.Q1 = ap7Var;
        izb.h(i2, r83Var, ap7Var);
        ap7Var.setOnSearchTextChange(new ylc(this, (byte) 1));
        hashSet.isEmpty();
        ap7Var.b.s(ki6.M0(2131745476, null), false);
        sz8 sz8Var = new sz8((byte) 16, getContext(), this);
        this.R1 = sz8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(zo7Var, 0, l3f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(ap7Var, l3f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(sz8Var, l3f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), r83Var, (gg9) null);
        this.U1 = ms0Var;
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        izb.h(i2, r83Var, ms0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = gyb.c6;
        zv9 V = gyb.V(gyb.u0(i6, this.H0), 6, 6);
        ezb M = izb.M(i6);
        linearLayout.setBackground(V);
        izb.j(linearLayout, V, null, M, r83Var);
        yi2 yi2Var = new yi2(24, r83Var, activity);
        this.T1 = yi2Var;
        yi2Var.b(gyb.xi, gyb.d7, gyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, l3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        izb.X(textView, gyb.d5, r83Var);
        zu2.p(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, l3f.t(-2, -2, 16, 9, 0, 0, 0));
        v9f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final dmc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yi2 yi2Var2;
                byte b = r2;
                dmc dmcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        dmcVar.T1.a(!yi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = dmcVar.O1;
                        ArrayList arrayList3 = dmcVar.h2;
                        HashSet hashSet2 = dmcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : dmcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(dmcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        vmc vmcVar = dmcVar.p2;
                                        if (vmcVar != null) {
                                            yi2 yi2Var3 = dmcVar.T1;
                                            vmcVar.a(Boolean.valueOf((yi2Var3 == null || !yi2Var3.a.q) ? false : false), hashSet2);
                                            dmcVar.p2 = null;
                                        }
                                        dmcVar.dismiss();
                                        return;
                                    }
                                    List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (wlc.b(j)) {
                                            o40.w(ki6.a0(null, null, 2131743300, si3.s(j)), new m41(dmcVar.c, dmcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        s35 s35Var = new s35(dmcVar.getContext(), dmcVar.a, j, d, new ylc(dmcVar, (byte) 0));
                                        s35Var.V0(false);
                                        s35Var.show();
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
        ms0Var.addView(linearLayout, l3f.t(-2, -2, 17, 0, 0, 0, 8));
        bp7 bp7Var = new bp7(this, getContext(), r83Var, (byte) 1);
        this.P1 = bp7Var;
        ms0Var.setAlpha(0.0f);
        ms0Var.setVisibility(8);
        bp7Var.setOnClickListener(new View.OnClickListener(this) {
            public final dmc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yi2 yi2Var2;
                byte b = r2;
                dmc dmcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        dmcVar.T1.a(!yi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = dmcVar.O1;
                        ArrayList arrayList3 = dmcVar.h2;
                        HashSet hashSet2 = dmcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : dmcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(dmcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        vmc vmcVar = dmcVar.p2;
                                        if (vmcVar != null) {
                                            yi2 yi2Var3 = dmcVar.T1;
                                            vmcVar.a(Boolean.valueOf((yi2Var3 == null || !yi2Var3.a.q) ? false : false), hashSet2);
                                            dmcVar.p2 = null;
                                        }
                                        dmcVar.dismiss();
                                        return;
                                    }
                                    List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (wlc.b(j)) {
                                            o40.w(ki6.a0(null, null, 2131743300, si3.s(j)), new m41(dmcVar.c, dmcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        s35 s35Var = new s35(dmcVar.getContext(), dmcVar.a, j, d, new ylc(dmcVar, (byte) 0));
                                        s35Var.V0(false);
                                        s35Var.show();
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
        ms0Var.addView(bp7Var, l3f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ms0Var, l3f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, l3f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        oba obaVar2 = this.f2;
        gg9 gg9Var = this.j1;
        obaVar2.n = arrayList;
        obaVar2.f = gg9Var;
        int i9 = this.s0;
        gg9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.k(new r8b(this, (byte) 9));
        this.j1.setOnItemClickListener(new cmc(this, r83Var, i));
        this.j1.setOnItemLongClickListener(new cmc(this));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new ks(this, (byte) 11));
        ap7Var.setText("");
        ap7Var.d.b(false);
        ap7Var.b(false, hashSet, new xlc(this, (byte) 11), null);
        zo7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(sy6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        oba obaVar = new oba(this.H0, getContext(), false);
        this.f2 = obaVar;
        obaVar.s = true;
        return obaVar;
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return ki6.M0(2131749338, null);
                    }
                    return ki6.M0(2131742979, null);
                }
            } else {
                return ki6.M0(2131749345, null);
            }
        }
        return ki6.M0(2131749339, null);
    }

    @Override
    public final void F() {
        super.F();
        bm.r(this.l2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        zo7 zo7Var = this.S1;
        zo7Var.setTranslationY(max);
        float translationY = zo7Var.getTranslationY() + zo7Var.getMeasuredHeight();
        ap7 ap7Var = this.Q1;
        ap7Var.setTranslationY(translationY);
        float translationY2 = ap7Var.getTranslationY() + ap7Var.getMeasuredHeight();
        sz8 sz8Var = this.R1;
        sz8Var.setTranslationY(translationY2);
        int measuredHeight = ap7Var.getMeasuredHeight() + zo7Var.getMeasuredHeight();
        this.j1.setTranslationY((sz8Var.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                bm.g3(new xlc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            bm.g3(new xlc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            bm.r(this.l2);
            a1(true, true);
        }
    }

    public final nba V0(nba nbaVar) {
        TLRPC.User user = nbaVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return nbaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final dmc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    dmc dmcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = dmcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            vmc vmcVar = dmcVar.p2;
                            if (vmcVar != null) {
                                vmcVar.a(Boolean.FALSE, hashSet);
                                dmcVar.p2 = null;
                            }
                            dmcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = dmcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            vmc vmcVar2 = dmcVar.p2;
                            if (vmcVar2 != null) {
                                vmcVar2.a(Boolean.TRUE, hashSet2);
                                dmcVar.p2 = null;
                            }
                            dmcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final dmc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    dmc dmcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = dmcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            vmc vmcVar = dmcVar.p2;
                            if (vmcVar != null) {
                                vmcVar.a(Boolean.FALSE, hashSet);
                                dmcVar.p2 = null;
                            }
                            dmcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = dmcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            vmc vmcVar2 = dmcVar.p2;
                            if (vmcVar2 != null) {
                                vmcVar2.a(Boolean.TRUE, hashSet2);
                                dmcVar.p2 = null;
                            }
                            dmcVar.dismiss();
                            return;
                    }
                }
            };
            nbaVar.n = r2;
            nbaVar.o = r3;
            return nbaVar;
        }
        nbaVar.m = new msb(this, user, (byte) 13);
        return nbaVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (oj7.s1(this.a).n4.F3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(by2.r(this.a).f0);
            this.b2.putAll(by2.r(this.a).h0);
            this.c2.addAll(by2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = ki6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = ki6.M0(2131753259, null);
        }
        cyb cybVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, cybVar).Q(2131623982, 36, M0).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        bp7 bp7Var = this.P1;
        boolean z2 = false;
        bp7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131752598, null));
        } else if (hashSet.size() == 0) {
            if (ki6.a0) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749417, "GiftPremiumProceedBtn"));
        }
        bp7Var.c(hashSet.size(), true);
        bp7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        bp7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dmc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int T;
        int T2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            gg9 gg9Var = this.j1;
            if (i2 >= gg9Var.getChildCount()) {
                break;
            }
            View childAt = gg9Var.getChildAt(i2);
            if ((childAt instanceof fca) && (T = RecyclerView.T(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (T2 < arrayList.size()) {
                    if (i == -1) {
                        i = T;
                    }
                    fca fcaVar = (fca) childAt;
                    fcaVar.c(((nba) arrayList.get(T2)).j, z);
                    fcaVar.i(z, 1.0f);
                    i3 = T;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            oba obaVar = this.f2;
            obaVar.m(i3, obaVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.V2) {
            dismiss();
        } else if (i == uv7.N) {
            bm.f3(new xlc(this, (byte) 0));
        } else if (i == uv7.U0) {
            bm.f3(new xlc(this, (byte) 7));
        } else if (i == uv7.G0) {
            bm.f3(new xlc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        bm.w1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        gg9 gg9Var = this.j1;
        if (gg9Var != null) {
            for (int i = 0; i < gg9Var.getChildCount(); i++) {
                try {
                    gg9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.a).b(this, uv7.V2);
        uv7.f(this.a).b(this, uv7.G0);
        uv7.f(this.a).b(this, uv7.N);
        uv7.f(this.a).b(this, uv7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.a).n(this, uv7.V2);
        uv7.f(this.a).n(this, uv7.G0);
        uv7.f(this.a).n(this, uv7.N);
        uv7.f(this.a).n(this, uv7.U0);
    }
}

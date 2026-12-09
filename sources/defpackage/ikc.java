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
public final class ikc extends wz0 implements zu7 {
    public final byte O1;
    public final mo7 P1;
    public final lo7 Q1;
    public final uy8 R1;
    public final ko7 S1;
    public final mi2 T1;
    public final ls0 U1;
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
    public laa f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public si2 k2;
    public final fsa l2;
    public int m2;
    public lb5 n2;
    public final HashSet o2;
    public zkc p2;

    public ikc(Activity activity, int i, f83 f83Var) {
        super(activity, null, true, false, f83Var);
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
        this.l2 = new fsa(this, (byte) 11);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = nwb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        laa laaVar = this.f2;
        if (laaVar != null) {
            laaVar.y = true;
        }
        ko7 ko7Var = new ko7(getContext(), f83Var, (byte) 1);
        this.S1 = ko7Var;
        ko7Var.setOnCloseClickListener(new ckc(this, (byte) 10));
        ko7Var.setText(E0());
        ko7Var.setCloseImageVisible(false);
        ko7Var.f.c(false, 0.0f);
        this.k2 = new si2(this, (byte) 4);
        lo7 lo7Var = new lo7(this, getContext(), f83Var, (byte) 1);
        this.Q1 = lo7Var;
        lxb.h(i2, f83Var, lo7Var);
        lo7Var.setOnSearchTextChange(new dkc(this, (byte) 1));
        hashSet.isEmpty();
        lo7Var.b.s(kh6.M0(2131745500, null), false);
        uy8 uy8Var = new uy8((byte) 16, getContext(), this);
        this.R1 = uy8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(ko7Var, 0, k1f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(lo7Var, k1f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(uy8Var, k1f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ls0 ls0Var = new ls0(getContext(), f83Var, (hf9) null);
        this.U1 = ls0Var;
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        lxb.h(i2, f83Var, ls0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = nwb.i6;
        pg0 Y = nwb.Y(nwb.w0(i6, this.H0), 6, 6);
        hxb M = lxb.M(i6);
        linearLayout.setBackground(Y);
        lxb.j(linearLayout, Y, null, M, f83Var);
        mi2 mi2Var = new mi2(24, f83Var, activity);
        this.T1 = mi2Var;
        mi2Var.b(nwb.Di, nwb.j7, nwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        lxb.X(textView, nwb.j5, f83Var);
        lu2.q(14.0f, 1, 2131751783, textView, null);
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        w7f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ikc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mi2 mi2Var2;
                byte b = r2;
                ikc ikcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ikcVar.T1.a(!mi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ikcVar.O1;
                        ArrayList arrayList3 = ikcVar.h2;
                        HashSet hashSet2 = ikcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ikcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(ikcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        zkc zkcVar = ikcVar.p2;
                                        if (zkcVar != null) {
                                            mi2 mi2Var3 = ikcVar.T1;
                                            zkcVar.a(Boolean.valueOf((mi2Var3 == null || !mi2Var3.a.q) ? false : false), hashSet2);
                                            ikcVar.p2 = null;
                                        }
                                        ikcVar.dismiss();
                                        return;
                                    }
                                    List d = wo0.d(wo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (bkc.b(j)) {
                                            k10.v(kh6.a0(null, null, 2131743330, gi3.s(j)), new m41(ikcVar.c, ikcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        a35 a35Var = new a35(ikcVar.getContext(), ikcVar.a, j, d, new dkc(ikcVar, (byte) 0));
                                        a35Var.V0(false);
                                        a35Var.show();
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
        ls0Var.addView(linearLayout, k1f.t(-2, -2, 17, 0, 0, 0, 8));
        mo7 mo7Var = new mo7(this, getContext(), f83Var, (byte) 1);
        this.P1 = mo7Var;
        ls0Var.setAlpha(0.0f);
        ls0Var.setVisibility(8);
        mo7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ikc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mi2 mi2Var2;
                byte b = r2;
                ikc ikcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ikcVar.T1.a(!mi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ikcVar.O1;
                        ArrayList arrayList3 = ikcVar.h2;
                        HashSet hashSet2 = ikcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ikcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(ikcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        zkc zkcVar = ikcVar.p2;
                                        if (zkcVar != null) {
                                            mi2 mi2Var3 = ikcVar.T1;
                                            zkcVar.a(Boolean.valueOf((mi2Var3 == null || !mi2Var3.a.q) ? false : false), hashSet2);
                                            ikcVar.p2 = null;
                                        }
                                        ikcVar.dismiss();
                                        return;
                                    }
                                    List d = wo0.d(wo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (bkc.b(j)) {
                                            k10.v(kh6.a0(null, null, 2131743330, gi3.s(j)), new m41(ikcVar.c, ikcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        a35 a35Var = new a35(ikcVar.getContext(), ikcVar.a, j, d, new dkc(ikcVar, (byte) 0));
                                        a35Var.V0(false);
                                        a35Var.show();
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
        ls0Var.addView(mo7Var, k1f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ls0Var, k1f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, k1f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        laa laaVar2 = this.f2;
        hf9 hf9Var = this.j1;
        laaVar2.n = arrayList;
        laaVar2.f = hf9Var;
        int i9 = this.s0;
        hf9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.j(new c7b(this, (byte) 9));
        this.j1.setOnItemClickListener(new hkc(this, f83Var, i));
        this.j1.setOnItemLongClickListener(new hkc(this));
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.j1.setItemAnimator(je3Var);
        this.j1.i(new js(this, (byte) 10));
        lo7Var.setText("");
        lo7Var.d.b(false);
        lo7Var.b(false, hashSet, new ckc(this, (byte) 11), null);
        ko7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(dy6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        laa laaVar = new laa(this.H0, getContext(), false);
        this.f2 = laaVar;
        laaVar.s = true;
        return laaVar;
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return kh6.M0(2131749355, null);
                    }
                    return kh6.M0(2131743010, null);
                }
            } else {
                return kh6.M0(2131749362, null);
            }
        }
        return kh6.M0(2131749356, null);
    }

    @Override
    public final void F() {
        super.F();
        bm.r(this.l2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        ko7 ko7Var = this.S1;
        ko7Var.setTranslationY(max);
        float translationY = ko7Var.getTranslationY() + ko7Var.getMeasuredHeight();
        lo7 lo7Var = this.Q1;
        lo7Var.setTranslationY(translationY);
        float translationY2 = lo7Var.getTranslationY() + lo7Var.getMeasuredHeight();
        uy8 uy8Var = this.R1;
        uy8Var.setTranslationY(translationY2);
        int measuredHeight = lo7Var.getMeasuredHeight() + ko7Var.getMeasuredHeight();
        this.j1.setTranslationY((uy8Var.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                bm.g3(new ckc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            bm.g3(new ckc(this, (byte) 3), 10L);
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

    public final kaa V0(kaa kaaVar) {
        TLRPC.User user = kaaVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return kaaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final ikc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    ikc ikcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ikcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            zkc zkcVar = ikcVar.p2;
                            if (zkcVar != null) {
                                zkcVar.a(Boolean.FALSE, hashSet);
                                ikcVar.p2 = null;
                            }
                            ikcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ikcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            zkc zkcVar2 = ikcVar.p2;
                            if (zkcVar2 != null) {
                                zkcVar2.a(Boolean.TRUE, hashSet2);
                                ikcVar.p2 = null;
                            }
                            ikcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final ikc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    ikc ikcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ikcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            zkc zkcVar = ikcVar.p2;
                            if (zkcVar != null) {
                                zkcVar.a(Boolean.FALSE, hashSet);
                                ikcVar.p2 = null;
                            }
                            ikcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ikcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            zkc zkcVar2 = ikcVar.p2;
                            if (zkcVar2 != null) {
                                zkcVar2.a(Boolean.TRUE, hashSet2);
                                ikcVar.p2 = null;
                            }
                            ikcVar.dismiss();
                            return;
                    }
                }
            };
            kaaVar.n = r2;
            kaaVar.o = r3;
            return kaaVar;
        }
        kaaVar.m = new ahb(this, user, (byte) 15);
        return kaaVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (xi7.s1(this.a).n4.H3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(sx2.r(this.a).f0);
            this.b2.putAll(sx2.r(this.a).h0);
            this.c2.addAll(sx2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = kh6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = kh6.M0(2131753258, null);
        }
        iwb iwbVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, iwbVar).Q(2131623982, 36, M0).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        mo7 mo7Var = this.P1;
        boolean z2 = false;
        mo7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) kh6.M0(2131752597, null));
        } else if (hashSet.size() == 0) {
            if (kh6.a0) {
                spannableStringBuilder.append((CharSequence) kh6.M0(2131749447, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) kh6.M0(2131749447, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) kh6.M0(2131749434, "GiftPremiumProceedBtn"));
        }
        mo7Var.c(hashSet.size(), true);
        mo7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        mo7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int S;
        int S2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            hf9 hf9Var = this.j1;
            if (i2 >= hf9Var.getChildCount()) {
                break;
            }
            View childAt = hf9Var.getChildAt(i2);
            if ((childAt instanceof cba) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    cba cbaVar = (cba) childAt;
                    cbaVar.c(((kaa) arrayList.get(S2)).j, z);
                    cbaVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            laa laaVar = this.f2;
            laaVar.m(i3, laaVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V2) {
            dismiss();
        } else if (i == dv7.N) {
            bm.f3(new ckc(this, (byte) 0));
        } else if (i == dv7.U0) {
            bm.f3(new ckc(this, (byte) 7));
        } else if (i == dv7.G0) {
            bm.f3(new ckc(this, (byte) 9));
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
        hf9 hf9Var = this.j1;
        if (hf9Var != null) {
            for (int i = 0; i < hf9Var.getChildCount(); i++) {
                try {
                    hf9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.V2);
        dv7.f(this.a).b(this, dv7.G0);
        dv7.f(this.a).b(this, dv7.N);
        dv7.f(this.a).b(this, dv7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.V2);
        dv7.f(this.a).n(this, dv7.G0);
        dv7.f(this.a).n(this, dv7.N);
        dv7.f(this.a).n(this, dv7.U0);
    }
}

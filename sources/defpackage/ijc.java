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
public final class ijc extends mz0 implements nt7 {
    public final byte O1;
    public final an7 P1;
    public final zm7 Q1;
    public final fx8 R1;
    public final ym7 S1;
    public final di2 T1;
    public final bs0 U1;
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
    public f9a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ji2 k2;
    public final wqa l2;
    public int m2;
    public aa5 n2;
    public final HashSet o2;
    public yjc p2;

    public ijc(Activity activity, int i, v73 v73Var) {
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
        this.g2 = pl.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new wqa(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = lvb.h5;
        H(i2);
        this.r = false;
        this.O1 = (byte) 4;
        f9a f9aVar = this.f2;
        if (f9aVar != null) {
            f9aVar.y = true;
        }
        ym7 ym7Var = new ym7(getContext(), v73Var, (byte) 1);
        this.S1 = ym7Var;
        ym7Var.setOnCloseClickListener(new cjc(this, (byte) 10));
        ym7Var.setText(E0());
        ym7Var.setCloseImageVisible(false);
        ym7Var.f.c(false, 0.0f);
        this.k2 = new ji2(this, (byte) 4);
        zm7 zm7Var = new zm7(this, getContext(), v73Var, (byte) 1);
        this.Q1 = zm7Var;
        jwb.h(i2, v73Var, zm7Var);
        zm7Var.setOnSearchTextChange(new djc(this, (byte) 1));
        hashSet.isEmpty();
        zm7Var.b.s(ag6.M0(2131745508, null), false);
        fx8 fx8Var = new fx8((byte) 15, getContext(), this);
        this.R1 = fx8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(ym7Var, 0, j0f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(zm7Var, j0f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(fx8Var, j0f.f(1.0f, -1, 55, i5, 0, i5, 0));
        bs0 bs0Var = new bs0(getContext(), v73Var, (td9) null);
        this.U1 = bs0Var;
        bs0Var.setClickable(true);
        bs0Var.setOrientation(1);
        bs0Var.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(10.0f), pl.M(10.0f));
        jwb.h(i2, v73Var, bs0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = lvb.i6;
        fg0 Y = lvb.Y(lvb.v0(i6, this.H0), 6, 6);
        fwb M = jwb.M(i6);
        linearLayout.setBackground(Y);
        jwb.j(linearLayout, Y, null, M, v73Var);
        di2 di2Var = new di2(24, v73Var, activity);
        this.T1 = di2Var;
        di2Var.b(lvb.Fi, lvb.j7, lvb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(di2Var, j0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        jwb.X(textView, lvb.j5, v73Var);
        zt2.q(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, j0f.t(-2, -2, 16, 9, 0, 0, 0));
        x6f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ijc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                di2 di2Var2;
                byte b = r2;
                ijc ijcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ijcVar.T1.a(!di2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ijcVar.O1;
                        ArrayList arrayList3 = ijcVar.h2;
                        HashSet hashSet2 = ijcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ijcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                pl.v1(ijcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        yjc yjcVar = ijcVar.p2;
                                        if (yjcVar != null) {
                                            di2 di2Var3 = ijcVar.T1;
                                            yjcVar.a(Boolean.valueOf((di2Var3 == null || !di2Var3.a.q) ? false : false), hashSet2);
                                            ijcVar.p2 = null;
                                        }
                                        ijcVar.dismiss();
                                        return;
                                    }
                                    List d = mo0.d(mo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (bjc.b(j)) {
                                            a10.v(ag6.a0(null, null, 2131743338, uh3.s(j)), new c41(ijcVar.c, ijcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        q15 q15Var = new q15(ijcVar.getContext(), ijcVar.a, j, d, new djc(ijcVar, (byte) 0));
                                        q15Var.V0(false);
                                        q15Var.show();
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
        bs0Var.addView(linearLayout, j0f.t(-2, -2, 17, 0, 0, 0, 8));
        an7 an7Var = new an7(this, getContext(), v73Var, (byte) 1);
        this.P1 = an7Var;
        bs0Var.setAlpha(0.0f);
        bs0Var.setVisibility(8);
        an7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ijc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                di2 di2Var2;
                byte b = r2;
                ijc ijcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        ijcVar.T1.a(!di2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = ijcVar.O1;
                        ArrayList arrayList3 = ijcVar.h2;
                        HashSet hashSet2 = ijcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : ijcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                pl.v1(ijcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        yjc yjcVar = ijcVar.p2;
                                        if (yjcVar != null) {
                                            di2 di2Var3 = ijcVar.T1;
                                            yjcVar.a(Boolean.valueOf((di2Var3 == null || !di2Var3.a.q) ? false : false), hashSet2);
                                            ijcVar.p2 = null;
                                        }
                                        ijcVar.dismiss();
                                        return;
                                    }
                                    List d = mo0.d(mo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (bjc.b(j)) {
                                            a10.v(ag6.a0(null, null, 2131743338, uh3.s(j)), new c41(ijcVar.c, ijcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        q15 q15Var = new q15(ijcVar.getContext(), ijcVar.a, j, d, new djc(ijcVar, (byte) 0));
                                        q15Var.V0(false);
                                        q15Var.show();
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
        bs0Var.addView(an7Var, j0f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(bs0Var, j0f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, j0f.f(300.0f, -1, 87, i8, 0, i8, pl.M(68.0f)));
        f9a f9aVar2 = this.f2;
        td9 td9Var = this.j1;
        f9aVar2.n = arrayList;
        f9aVar2.f = td9Var;
        int i9 = this.s0;
        td9Var.setPadding(i9, 0, i9, pl.M(60.0f));
        this.j1.j(new p6b(this, (byte) 8));
        this.j1.setOnItemClickListener(new hjc(this, v73Var, i));
        this.j1.setOnItemLongClickListener(new hjc(this));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new xr(this, (byte) 10));
        zm7Var.setText("");
        zm7Var.d.b(false);
        zm7Var.b(false, hashSet, new cjc(this, (byte) 11), null);
        ym7Var.setText(E0());
        iz0 iz0Var = this.k1;
        if (iz0Var != null) {
            iz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(sw6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        f9a f9aVar = new f9a(this.H0, getContext(), false);
        this.f2 = f9aVar;
        f9aVar.s = true;
        return f9aVar;
    }

    @Override
    public final void E() {
        super.E();
        pl.r(this.l2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return ag6.M0(2131749363, null);
                    }
                    return ag6.M0(2131743018, null);
                }
            } else {
                return ag6.M0(2131749370, null);
            }
        }
        return ag6.M0(2131749364, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, pl.m - pl.M(8.0f)) + pl.M(8.0f);
        ym7 ym7Var = this.S1;
        ym7Var.setTranslationY(max);
        float translationY = ym7Var.getTranslationY() + ym7Var.getMeasuredHeight();
        zm7 zm7Var = this.Q1;
        zm7Var.setTranslationY(translationY);
        float translationY2 = zm7Var.getTranslationY() + zm7Var.getMeasuredHeight();
        fx8 fx8Var = this.R1;
        fx8Var.setTranslationY(translationY2);
        int measuredHeight = zm7Var.getMeasuredHeight() + ym7Var.getMeasuredHeight();
        this.j1.setTranslationY((fx8Var.getMeasuredHeight() + measuredHeight) - pl.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                pl.f3(new cjc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            pl.f3(new cjc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            pl.r(this.l2);
            a1(true, true);
        }
    }

    public final e9a V0(e9a e9aVar) {
        TLRPC.User user = e9aVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return e9aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final ijc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    ijc ijcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ijcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            yjc yjcVar = ijcVar.p2;
                            if (yjcVar != null) {
                                yjcVar.a(Boolean.FALSE, hashSet);
                                ijcVar.p2 = null;
                            }
                            ijcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ijcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            yjc yjcVar2 = ijcVar.p2;
                            if (yjcVar2 != null) {
                                yjcVar2.a(Boolean.TRUE, hashSet2);
                                ijcVar.p2 = null;
                            }
                            ijcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final ijc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    ijc ijcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = ijcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            yjc yjcVar = ijcVar.p2;
                            if (yjcVar != null) {
                                yjcVar.a(Boolean.FALSE, hashSet);
                                ijcVar.p2 = null;
                            }
                            ijcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = ijcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            yjc yjcVar2 = ijcVar.p2;
                            if (yjcVar2 != null) {
                                yjcVar2.a(Boolean.TRUE, hashSet2);
                                ijcVar.p2 = null;
                            }
                            ijcVar.dismiss();
                            return;
                    }
                }
            };
            e9aVar.n = r2;
            e9aVar.o = r3;
            return e9aVar;
        }
        e9aVar.m = new npb(this, user, (byte) 13);
        return e9aVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (kh7.s1(this.a).n4.H3.f() - this.o2.size()) - 1);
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
            M0 = ag6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = ag6.M0(2131753257, null);
        }
        hvb hvbVar = this.H0;
        cy0 cy0Var = this.c;
        new c41(cy0Var, hvbVar).Q(2131623982, 36, M0).k(true);
        try {
            cy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        an7 an7Var = this.P1;
        boolean z2 = false;
        an7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ag6.M0(2131752596, null));
        } else if (hashSet.size() == 0) {
            if (ag6.a0) {
                spannableStringBuilder.append((CharSequence) ag6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ag6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ag6.M0(2131749442, "GiftPremiumProceedBtn"));
        }
        an7Var.c(hashSet.size(), true);
        an7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        an7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int S;
        int S2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            td9 td9Var = this.j1;
            if (i2 >= td9Var.getChildCount()) {
                break;
            }
            View childAt = td9Var.getChildAt(i2);
            if ((childAt instanceof w9a) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    w9a w9aVar = (w9a) childAt;
                    w9aVar.c(((e9a) arrayList.get(S2)).j, z);
                    w9aVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            f9a f9aVar = this.f2;
            f9aVar.m(i3, f9aVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.V2) {
            dismiss();
        } else if (i == rt7.N) {
            pl.e3(new cjc(this, (byte) 0));
        } else if (i == rt7.U0) {
            pl.e3(new cjc(this, (byte) 7));
        } else if (i == rt7.G0) {
            pl.e3(new cjc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        pl.v1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        td9 td9Var = this.j1;
        if (td9Var != null) {
            for (int i = 0; i < td9Var.getChildCount(); i++) {
                try {
                    td9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.a).b(this, rt7.V2);
        rt7.f(this.a).b(this, rt7.G0);
        rt7.f(this.a).b(this, rt7.N);
        rt7.f(this.a).b(this, rt7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.a).n(this, rt7.V2);
        rt7.f(this.a).n(this, rt7.G0);
        rt7.f(this.a).n(this, rt7.N);
        rt7.f(this.a).n(this, rt7.U0);
    }
}

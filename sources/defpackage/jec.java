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
public final class jec extends oy0 implements ap7 {
    public final byte S1;
    public final xj7 T1;
    public final wj7 U1;
    public final vs8 V1;
    public final vj7 W1;
    public final xg2 X1;
    public final dr0 Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashSet b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final HashMap f2;
    public final ArrayList g2;
    public final LinkedHashMap h2;
    public String i2;
    public y4a j2;
    public int k2;
    public final ArrayList l2;
    public boolean m2;
    public float n2;
    public ch2 o2;
    public final pxa p2;
    public int q2;
    public w65 r2;
    public final HashSet s2;
    public zec t2;

    public jec(Activity activity, int i, f63 f63Var) {
        super(activity, null, true, false, f63Var);
        this.Z1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.a2 = arrayList;
        HashSet hashSet = new HashSet();
        this.b2 = hashSet;
        this.c2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.d2 = arrayList2;
        this.e2 = new ArrayList();
        this.f2 = new HashMap();
        this.g2 = new ArrayList();
        this.h2 = new LinkedHashMap();
        this.k2 = gl.M(120.0f);
        this.l2 = new ArrayList();
        this.m2 = false;
        this.p2 = new pxa(this, (byte) 9);
        this.q2 = -1;
        this.s2 = new HashSet();
        this.a = i;
        int i2 = pqb.h5;
        L(i2);
        this.s = false;
        this.S1 = (byte) 4;
        y4a y4aVar = this.j2;
        if (y4aVar != null) {
            y4aVar.y = true;
        }
        vj7 vj7Var = new vj7(getContext(), f63Var, (byte) 1);
        this.W1 = vj7Var;
        vj7Var.setOnCloseClickListener(new dec(this, (byte) 10));
        vj7Var.setText(K0());
        vj7Var.setCloseImageVisible(false);
        vj7Var.f.c(false, 0.0f);
        this.o2 = new ch2(this, (byte) 4);
        wj7 wj7Var = new wj7(this, getContext(), f63Var, (byte) 1);
        this.U1 = wj7Var;
        nrb.h(i2, f63Var, wj7Var);
        wj7Var.setOnSearchTextChange(new eec(this, (byte) 1));
        hashSet.isEmpty();
        wj7Var.b.r(sc6.M0(2131745556, null), false);
        vs8 vs8Var = new vs8((byte) 16, getContext(), this);
        this.V1 = vs8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(vj7Var, 0, que.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(wj7Var, que.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(vs8Var, que.f(1.0f, -1, 55, i5, 0, i5, 0));
        dr0 dr0Var = new dr0(getContext(), f63Var, (l99) null);
        this.Y1 = dr0Var;
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        nrb.h(i2, f63Var, dr0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = pqb.i6;
        hf0 Y = pqb.Y(pqb.v0(i6, this.J0), 6, 6);
        jrb M = nrb.M(i6);
        linearLayout.setBackground(Y);
        nrb.j(linearLayout, Y, null, M, f63Var);
        xg2 xg2Var = new xg2(24, f63Var, activity);
        this.X1 = xg2Var;
        xg2Var.b(pqb.Fi, pqb.j7, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(xg2Var, que.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        nrb.X(textView, pqb.j5, f63Var);
        ks2.r(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, que.t(-2, -2, 16, 9, 0, 0, 0));
        g1f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final jec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xg2 xg2Var2;
                byte b = r2;
                jec jecVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        jecVar.X1.a(!xg2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = jecVar.S1;
                        ArrayList arrayList3 = jecVar.l2;
                        HashSet hashSet2 = jecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : jecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(jecVar.U1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        zec zecVar = jecVar.t2;
                                        if (zecVar != null) {
                                            xg2 xg2Var3 = jecVar.X1;
                                            zecVar.a(Boolean.valueOf((xg2Var3 == null || !xg2Var3.a.q) ? false : false), hashSet2);
                                            jecVar.t2 = null;
                                        }
                                        jecVar.dismiss();
                                        return;
                                    }
                                    List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (cec.b(j)) {
                                            b00.v(sc6.a0(null, null, 2131743389, fg3.s(j)), new e31(jecVar.c, jecVar.J0), 2131624012, 36);
                                            return;
                                        }
                                        vy4 vy4Var = new vy4(jecVar.getContext(), jecVar.a, j, d, new eec(jecVar, (byte) 0));
                                        vy4Var.b1(false);
                                        vy4Var.show();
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
        dr0Var.addView(linearLayout, que.t(-2, -2, 17, 0, 0, 0, 8));
        xj7 xj7Var = new xj7(this, getContext(), f63Var, (byte) 1);
        this.T1 = xj7Var;
        dr0Var.setAlpha(0.0f);
        dr0Var.setVisibility(8);
        xj7Var.setOnClickListener(new View.OnClickListener(this) {
            public final jec b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xg2 xg2Var2;
                byte b = r2;
                jec jecVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        jecVar.X1.a(!xg2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = jecVar.S1;
                        ArrayList arrayList3 = jecVar.l2;
                        HashSet hashSet2 = jecVar.b2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : jecVar.h2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(jecVar.U1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        zec zecVar = jecVar.t2;
                                        if (zecVar != null) {
                                            xg2 xg2Var3 = jecVar.X1;
                                            zecVar.a(Boolean.valueOf((xg2Var3 == null || !xg2Var3.a.q) ? false : false), hashSet2);
                                            jecVar.t2 = null;
                                        }
                                        jecVar.dismiss();
                                        return;
                                    }
                                    List d = on0.d(on0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (cec.b(j)) {
                                            b00.v(sc6.a0(null, null, 2131743389, fg3.s(j)), new e31(jecVar.c, jecVar.J0), 2131624012, 36);
                                            return;
                                        }
                                        vy4 vy4Var = new vy4(jecVar.getContext(), jecVar.a, j, d, new eec(jecVar, (byte) 0));
                                        vy4Var.b1(false);
                                        vy4Var.show();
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
        dr0Var.addView(xj7Var, que.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.u0;
        viewGroup4.addView(dr0Var, que.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.u0;
        viewGroup5.addView(frameLayout, que.f(300.0f, -1, 87, i8, 0, i8, gl.M(68.0f)));
        y4a y4aVar2 = this.j2;
        l99 l99Var = this.n1;
        y4aVar2.n = arrayList;
        y4aVar2.f = l99Var;
        int i9 = this.u0;
        l99Var.setPadding(i9, 0, i9, gl.M(60.0f));
        this.n1.j(new v6b(this, (byte) 6));
        this.n1.setOnItemClickListener(new iec(this, f63Var, i));
        this.n1.setOnItemLongClickListener(new iec(this));
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.n1.setItemAnimator(ic3Var);
        this.n1.i(new kr(this, (byte) 10));
        wj7Var.setText("");
        wj7Var.d.b(false);
        wj7Var.b(false, hashSet, new dec(this, (byte) 11), null);
        vj7Var.setText(K0());
        ky0 ky0Var = this.o1;
        if (ky0Var != null) {
            ky0Var.setTitle(K0());
        }
        f1(false);
        d1(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(ot6.d0(this.a).j1);
        }
        h1(false, true);
    }

    @Override
    public final void H() {
        super.H();
        gl.r(this.p2);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        y4a y4aVar = new y4a(this.J0, getContext(), false);
        this.j2 = y4aVar;
        y4aVar.s = true;
        return y4aVar;
    }

    @Override
    public final CharSequence K0() {
        byte b = this.S1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return sc6.M0(2131749363, null);
                    }
                    return sc6.M0(2131743069, null);
                }
            } else {
                return sc6.M0(2131749370, null);
            }
        }
        return sc6.M0(2131749364, null);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        float max = Math.max(i, gl.m - gl.M(8.0f)) + gl.M(8.0f);
        vj7 vj7Var = this.W1;
        vj7Var.setTranslationY(max);
        float translationY = vj7Var.getTranslationY() + vj7Var.getMeasuredHeight();
        wj7 wj7Var = this.U1;
        wj7Var.setTranslationY(translationY);
        float translationY2 = wj7Var.getTranslationY() + wj7Var.getMeasuredHeight();
        vs8 vs8Var = this.V1;
        vs8Var.setTranslationY(translationY2);
        int measuredHeight = wj7Var.getMeasuredHeight() + vj7Var.getMeasuredHeight();
        this.n1.setTranslationY((vs8Var.getMeasuredHeight() + measuredHeight) - gl.M(8.0f));
    }

    @Override
    public final void Z(Configuration configuration) {
        g1(false, true);
    }

    public final void Z0() {
        byte b;
        if (this.b2.isEmpty() && (b = this.S1) != 1 && b != 2 && b != 4) {
            if (this.m2) {
                this.m2 = false;
                gl.e3(new dec(this, (byte) 4), 10L);
            }
        } else if (!this.m2) {
            this.m2 = true;
            gl.e3(new dec(this, (byte) 3), 10L);
        }
    }

    public final void a1() {
        if (!TextUtils.isEmpty(this.i2)) {
            this.i2 = null;
            this.U1.setText("");
            gl.r(this.p2);
            g1(true, true);
        }
    }

    public final x4a b1(x4a x4aVar) {
        TLRPC.User user = x4aVar.c;
        if (this.S1 == 4) {
            if (user == null) {
                return x4aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final jec b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    jec jecVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = jecVar.b2;
                            hashSet.add(Long.valueOf(j2));
                            zec zecVar = jecVar.t2;
                            if (zecVar != null) {
                                zecVar.a(Boolean.FALSE, hashSet);
                                jecVar.t2 = null;
                            }
                            jecVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = jecVar.b2;
                            hashSet2.add(Long.valueOf(j2));
                            zec zecVar2 = jecVar.t2;
                            if (zecVar2 != null) {
                                zecVar2.a(Boolean.TRUE, hashSet2);
                                jecVar.t2 = null;
                            }
                            jecVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final jec b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    jec jecVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = jecVar.b2;
                            hashSet.add(Long.valueOf(j2));
                            zec zecVar = jecVar.t2;
                            if (zecVar != null) {
                                zecVar.a(Boolean.FALSE, hashSet);
                                jecVar.t2 = null;
                            }
                            jecVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = jecVar.b2;
                            hashSet2.add(Long.valueOf(j2));
                            zec zecVar2 = jecVar.t2;
                            if (zecVar2 != null) {
                                zecVar2.a(Boolean.TRUE, hashSet2);
                                jecVar.t2 = null;
                            }
                            jecVar.dismiss();
                            return;
                    }
                }
            };
            x4aVar.n = r2;
            x4aVar.o = r3;
            return x4aVar;
        }
        x4aVar.m = new slb(this, user, (byte) 11);
        return x4aVar;
    }

    public final int c1() {
        if (this.S1 == 4) {
            return Math.max(0, (ce7.s1(this.a).l4.E3.f() - this.s2.size()) - 1);
        }
        return 10;
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.c2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(uv2.r(this.a).f0);
            this.f2.putAll(uv2.r(this.a).h0);
            this.g2.addAll(uv2.r(this.a).i0);
            if (z) {
                g1(true, true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.U2) {
            dismiss();
        } else if (i == ep7.N) {
            gl.d3(new dec(this, (byte) 0));
        } else if (i == ep7.S0) {
            gl.d3(new dec(this, (byte) 7));
        } else if (i == ep7.E0) {
            gl.d3(new dec(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        gl.u1(this.U1.getEditText());
        super.dismiss();
    }

    public final void e1() {
        String M0;
        if (this.S1 == 4) {
            M0 = sc6.H(',', "UserSelectorLimit", c1());
        } else {
            M0 = sc6.M0(2131753257, null);
        }
        kqb kqbVar = this.J0;
        ex0 ex0Var = this.c;
        new e31(ex0Var, kqbVar).Q(2131623982, 36, M0).k(true);
        try {
            ex0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void f1(boolean z) {
        xj7 xj7Var = this.T1;
        boolean z2 = false;
        xj7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.S1;
        HashSet hashSet = this.b2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) sc6.M0(2131752596, null));
        } else if (hashSet.size() == 0) {
            if (sc6.a0) {
                spannableStringBuilder.append((CharSequence) sc6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.o2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) sc6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) sc6.M0(2131749442, "GiftPremiumProceedBtn"));
        }
        xj7Var.c(hashSet.size(), true);
        xj7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        xj7Var.setEnabled(z2);
    }

    public final void g1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jec.g1(boolean, boolean):void");
    }

    public final void h1(boolean z, boolean z2) {
        int S;
        int S2;
        g1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            l99 l99Var = this.n1;
            if (i2 >= l99Var.getChildCount()) {
                break;
            }
            View childAt = l99Var.getChildAt(i2);
            if ((childAt instanceof p5a) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.a2;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    p5a p5aVar = (p5a) childAt;
                    p5aVar.c(((x4a) arrayList.get(S2)).j, z);
                    p5aVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.j2.l(0, i);
            y4a y4aVar = this.j2;
            y4aVar.l(i3, y4aVar.b() - i3);
        }
        f1(z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.a).b(this, ep7.U2);
        ep7.f(this.a).b(this, ep7.E0);
        ep7.f(this.a).b(this, ep7.N);
        ep7.f(this.a).b(this, ep7.S0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.a).n(this, ep7.U2);
        ep7.f(this.a).n(this, ep7.E0);
        ep7.f(this.a).n(this, ep7.N);
        ep7.f(this.a).n(this, ep7.S0);
    }

    @Override
    public final void p0() {
        super.p0();
        l99 l99Var = this.n1;
        if (l99Var != null) {
            for (int i = 0; i < l99Var.getChildCount(); i++) {
                try {
                    l99Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            }
        }
    }
}

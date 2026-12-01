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
public final class sgc extends zy0 implements gr7 {
    public final byte O1;
    public final yl7 P1;
    public final xl7 Q1;
    public final ev8 R1;
    public final wl7 S1;
    public final qh2 T1;
    public final or0 U1;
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
    public f7a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public wh2 k2;
    public final woa l2;
    public int m2;
    public w85 n2;
    public final HashSet o2;
    public ihc p2;

    public sgc(Activity activity, int i, c73 c73Var) {
        super(activity, null, true, false, c73Var);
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
        this.g2 = gl.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new woa(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = zsb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        f7a f7aVar = this.f2;
        if (f7aVar != null) {
            f7aVar.y = true;
        }
        wl7 wl7Var = new wl7(getContext(), c73Var, (byte) 1);
        this.S1 = wl7Var;
        wl7Var.setOnCloseClickListener(new mgc(this, (byte) 10));
        wl7Var.setText(E0());
        wl7Var.setCloseImageVisible(false);
        wl7Var.f.c(false, 0.0f);
        this.k2 = new wh2(this, (byte) 4);
        xl7 xl7Var = new xl7(this, getContext(), c73Var, (byte) 1);
        this.Q1 = xl7Var;
        xtb.h(i2, c73Var, xl7Var);
        xl7Var.setOnSearchTextChange(new ngc(this, (byte) 1));
        hashSet.isEmpty();
        xl7Var.b.r(ue6.M0(2131745556, null), false);
        ev8 ev8Var = new ev8((byte) 16, getContext(), this);
        this.R1 = ev8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(wl7Var, 0, rxe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(xl7Var, rxe.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(ev8Var, rxe.f(1.0f, -1, 55, i5, 0, i5, 0));
        or0 or0Var = new or0(getContext(), c73Var, (qb9) null);
        this.U1 = or0Var;
        or0Var.setClickable(true);
        or0Var.setOrientation(1);
        or0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        xtb.h(i2, c73Var, or0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = zsb.i6;
        rf0 Y = zsb.Y(zsb.v0(i6, this.H0), 6, 6);
        ttb M = xtb.M(i6);
        linearLayout.setBackground(Y);
        xtb.j(linearLayout, Y, null, M, c73Var);
        qh2 qh2Var = new qh2(24, c73Var, activity);
        this.T1 = qh2Var;
        qh2Var.b(zsb.Fi, zsb.j7, zsb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(qh2Var, rxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        xtb.X(textView, zsb.j5, c73Var);
        et2.q(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, rxe.t(-2, -2, 16, 9, 0, 0, 0));
        c4f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final sgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                qh2 qh2Var2;
                byte b = r2;
                sgc sgcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        sgcVar.T1.a(!qh2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = sgcVar.O1;
                        ArrayList arrayList3 = sgcVar.h2;
                        HashSet hashSet2 = sgcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : sgcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(sgcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        ihc ihcVar = sgcVar.p2;
                                        if (ihcVar != null) {
                                            qh2 qh2Var3 = sgcVar.T1;
                                            ihcVar.a(Boolean.valueOf((qh2Var3 == null || !qh2Var3.a.q) ? false : false), hashSet2);
                                            sgcVar.p2 = null;
                                        }
                                        sgcVar.dismiss();
                                        return;
                                    }
                                    List d = zn0.d(zn0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (lgc.b(j)) {
                                            m00.v(ue6.a0(null, null, 2131743389, bh3.s(j)), new p31(sgcVar.c, sgcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        m05 m05Var = new m05(sgcVar.getContext(), sgcVar.a, j, d, new ngc(sgcVar, (byte) 0));
                                        m05Var.V0(false);
                                        m05Var.show();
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
        or0Var.addView(linearLayout, rxe.t(-2, -2, 17, 0, 0, 0, 8));
        yl7 yl7Var = new yl7(this, getContext(), c73Var, (byte) 1);
        this.P1 = yl7Var;
        or0Var.setAlpha(0.0f);
        or0Var.setVisibility(8);
        yl7Var.setOnClickListener(new View.OnClickListener(this) {
            public final sgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                qh2 qh2Var2;
                byte b = r2;
                sgc sgcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        sgcVar.T1.a(!qh2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = sgcVar.O1;
                        ArrayList arrayList3 = sgcVar.h2;
                        HashSet hashSet2 = sgcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : sgcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                gl.u1(sgcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        ihc ihcVar = sgcVar.p2;
                                        if (ihcVar != null) {
                                            qh2 qh2Var3 = sgcVar.T1;
                                            ihcVar.a(Boolean.valueOf((qh2Var3 == null || !qh2Var3.a.q) ? false : false), hashSet2);
                                            sgcVar.p2 = null;
                                        }
                                        sgcVar.dismiss();
                                        return;
                                    }
                                    List d = zn0.d(zn0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (lgc.b(j)) {
                                            m00.v(ue6.a0(null, null, 2131743389, bh3.s(j)), new p31(sgcVar.c, sgcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        m05 m05Var = new m05(sgcVar.getContext(), sgcVar.a, j, d, new ngc(sgcVar, (byte) 0));
                                        m05Var.V0(false);
                                        m05Var.show();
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
        or0Var.addView(yl7Var, rxe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(or0Var, rxe.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, rxe.f(300.0f, -1, 87, i8, 0, i8, gl.M(68.0f)));
        f7a f7aVar2 = this.f2;
        qb9 qb9Var = this.j1;
        f7aVar2.n = arrayList;
        f7aVar2.f = qb9Var;
        int i9 = this.s0;
        qb9Var.setPadding(i9, 0, i9, gl.M(60.0f));
        this.j1.j(new t5b(this, (byte) 7));
        this.j1.setOnItemClickListener(new rgc(this, c73Var, i));
        this.j1.setOnItemLongClickListener(new rgc(this));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        this.j1.i(new jr(this, (byte) 10));
        xl7Var.setText("");
        xl7Var.d.b(false);
        xl7Var.b(false, hashSet, new mgc(this, (byte) 11), null);
        wl7Var.setText(E0());
        vy0 vy0Var = this.k1;
        if (vy0Var != null) {
            vy0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(nv6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        f7a f7aVar = new f7a(this.H0, getContext(), false);
        this.f2 = f7aVar;
        f7aVar.s = true;
        return f7aVar;
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return ue6.M0(2131749363, null);
                    }
                    return ue6.M0(2131743069, null);
                }
            } else {
                return ue6.M0(2131749370, null);
            }
        }
        return ue6.M0(2131749364, null);
    }

    @Override
    public final void F() {
        super.F();
        gl.r(this.l2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, gl.m - gl.M(8.0f)) + gl.M(8.0f);
        wl7 wl7Var = this.S1;
        wl7Var.setTranslationY(max);
        float translationY = wl7Var.getTranslationY() + wl7Var.getMeasuredHeight();
        xl7 xl7Var = this.Q1;
        xl7Var.setTranslationY(translationY);
        float translationY2 = xl7Var.getTranslationY() + xl7Var.getMeasuredHeight();
        ev8 ev8Var = this.R1;
        ev8Var.setTranslationY(translationY2);
        int measuredHeight = xl7Var.getMeasuredHeight() + wl7Var.getMeasuredHeight();
        this.j1.setTranslationY((ev8Var.getMeasuredHeight() + measuredHeight) - gl.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                gl.e3(new mgc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            gl.e3(new mgc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            gl.r(this.l2);
            a1(true, true);
        }
    }

    public final e7a V0(e7a e7aVar) {
        TLRPC.User user = e7aVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return e7aVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final sgc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    sgc sgcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = sgcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            ihc ihcVar = sgcVar.p2;
                            if (ihcVar != null) {
                                ihcVar.a(Boolean.FALSE, hashSet);
                                sgcVar.p2 = null;
                            }
                            sgcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = sgcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            ihc ihcVar2 = sgcVar.p2;
                            if (ihcVar2 != null) {
                                ihcVar2.a(Boolean.TRUE, hashSet2);
                                sgcVar.p2 = null;
                            }
                            sgcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final sgc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    sgc sgcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = sgcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            ihc ihcVar = sgcVar.p2;
                            if (ihcVar != null) {
                                ihcVar.a(Boolean.FALSE, hashSet);
                                sgcVar.p2 = null;
                            }
                            sgcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = sgcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            ihc ihcVar2 = sgcVar.p2;
                            if (ihcVar2 != null) {
                                ihcVar2.a(Boolean.TRUE, hashSet2);
                                sgcVar.p2 = null;
                            }
                            sgcVar.dismiss();
                            return;
                    }
                }
            };
            e7aVar.n = r2;
            e7aVar.o = r3;
            return e7aVar;
        }
        e7aVar.m = new dnb(this, user, (byte) 12);
        return e7aVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (fg7.s1(this.a).l4.F3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(pw2.r(this.a).f0);
            this.b2.putAll(pw2.r(this.a).h0);
            this.c2.addAll(pw2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = ue6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = ue6.M0(2131753257, null);
        }
        vsb vsbVar = this.H0;
        px0 px0Var = this.c;
        new p31(px0Var, vsbVar).Q(2131623982, 36, M0).k(true);
        try {
            px0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        yl7 yl7Var = this.P1;
        boolean z2 = false;
        yl7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131752596, null));
        } else if (hashSet.size() == 0) {
            if (ue6.a0) {
                spannableStringBuilder.append((CharSequence) ue6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ue6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131749442, "GiftPremiumProceedBtn"));
        }
        yl7Var.c(hashSet.size(), true);
        yl7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        yl7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int S;
        int S2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            qb9 qb9Var = this.j1;
            if (i2 >= qb9Var.getChildCount()) {
                break;
            }
            View childAt = qb9Var.getChildAt(i2);
            if ((childAt instanceof w7a) && (S = RecyclerView.S(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (S2 < arrayList.size()) {
                    if (i == -1) {
                        i = S;
                    }
                    w7a w7aVar = (w7a) childAt;
                    w7aVar.c(((e7a) arrayList.get(S2)).j, z);
                    w7aVar.i(z, 1.0f);
                    i3 = S;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.l(0, i);
            f7a f7aVar = this.f2;
            f7aVar.l(i3, f7aVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.T2) {
            dismiss();
        } else if (i == kr7.N) {
            gl.d3(new mgc(this, (byte) 0));
        } else if (i == kr7.S0) {
            gl.d3(new mgc(this, (byte) 7));
        } else if (i == kr7.E0) {
            gl.d3(new mgc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        gl.u1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        qb9 qb9Var = this.j1;
        if (qb9Var != null) {
            for (int i = 0; i < qb9Var.getChildCount(); i++) {
                try {
                    qb9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.f(this.a).b(this, kr7.T2);
        kr7.f(this.a).b(this, kr7.E0);
        kr7.f(this.a).b(this, kr7.N);
        kr7.f(this.a).b(this, kr7.S0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.a).n(this, kr7.T2);
        kr7.f(this.a).n(this, kr7.E0);
        kr7.f(this.a).n(this, kr7.N);
        kr7.f(this.a).n(this, kr7.S0);
    }
}

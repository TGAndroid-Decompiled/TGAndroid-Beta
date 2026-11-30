package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class pv5 extends FrameLayout implements qrb {
    public final de0 a;
    public final xpa b;
    public final xpa c;
    public final rb0 d;
    public final yg2 e;
    public tv2 f;
    public CharSequence h;
    public int n;

    public pv5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(23.0f));
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(de0Var, rwe.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = xd6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, rwe.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, rwe.l(1.0f, 0, 58));
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(15);
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xpaVar.setGravity(i3 | 48);
        if (xd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(xpaVar, rwe.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.c = xpaVar2;
        xpaVar2.setTextSize(13);
        if (xd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        xpaVar2.setGravity(i5 | 48);
        if (xd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(xpaVar2, rwe.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            yg2 yg2Var = new yg2(21, null, context);
            this.e = yg2Var;
            yg2Var.b(-1, xrb.d6, xrb.k7);
            yg2Var.setDrawUnchecked(false);
            yg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = xd6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(yg2Var, rwe.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        jz8 jz8Var = new jz8(context);
        jz8Var.setText(xd6.M0(2131748920, null));
        jz8Var.setTextSize(1, 14.0f);
        vsb.X(jz8Var, xrb.Ji, null);
        jz8Var.setProgressColor(xrb.w0(null, xrb.Ei, false));
        int i8 = xrb.Yl;
        hf0 e = prb.e(xrb.w0(null, i8, false), 16.0f);
        rsb M = vsb.M(i8);
        rsb e2 = vsb.e(i8);
        jz8Var.setBackground(e);
        vsb.j(jz8Var, e, M, e2, null);
        jz8Var.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        linearLayout.addView(jz8Var, rwe.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        jz8Var.setOnClickListener(new uc5(this, (byte) 11));
    }

    public final void a(tv2 tv2Var, CharSequence charSequence) {
        this.f = tv2Var;
        this.h = charSequence;
        if (tv2Var == null) {
            return;
        }
        String str = tv2Var.i;
        String str2 = tv2Var.j;
        rb0 rb0Var = this.d;
        rb0Var.j(tv2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        xpa xpaVar = this.b;
        if (charSequence2 != null) {
            xpaVar.l(charSequence2, true);
        } else {
            tv2 tv2Var2 = this.f;
            xpaVar.l(wv2.m(0, tv2Var2.i, tv2Var2.j), false);
        }
        int i = xrb.y6;
        Integer valueOf = Integer.valueOf(i);
        xpa xpaVar2 = this.c;
        xpaVar2.setTag(valueOf);
        vsb.W(xpaVar2, i, null);
        tv2 tv2Var3 = this.f;
        int i2 = tv2Var3.l;
        if (i2 > 0) {
            xpaVar2.l(xd6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            xpaVar2.l((CharSequence) tv2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(rb0Var);
    }

    public tv2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = (((((((((((((xrb.w0(null, xrb.J7, false) * 31) + xrb.w0(null, xrb.O7, false)) * 31) + xrb.w0(null, xrb.P7, false)) * 31) + xrb.w0(null, xrb.Q7, false)) * 31) + xrb.w0(null, xrb.R7, false)) * 31) + xrb.w0(null, xrb.S7, false)) * 31) + xrb.w0(null, xrb.T7, false)) * 31) + xrb.w0(null, xrb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                de0 de0Var = this.a;
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

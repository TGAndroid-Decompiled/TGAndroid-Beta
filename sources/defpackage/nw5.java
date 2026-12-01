package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class nw5 extends FrameLayout implements ssb {
    public final ne0 a;
    public final ara b;
    public final ara c;
    public final bc0 d;
    public final qh2 e;
    public mw2 f;
    public CharSequence h;
    public int n;

    public nw5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new bc0((vsb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(ne0Var, rxe.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ue6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, rxe.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, rxe.l(1.0f, 0, 58));
        ara araVar = new ara(context);
        this.b = araVar;
        xtb.W(araVar, zsb.G6, null);
        araVar.setTypeface(gl.o());
        araVar.setTextSize(15);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        araVar.setGravity(i3 | 48);
        if (ue6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(araVar, rxe.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        ara araVar2 = new ara(context);
        this.c = araVar2;
        araVar2.setTextSize(13);
        if (ue6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        araVar2.setGravity(i5 | 48);
        if (ue6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(araVar2, rxe.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            qh2 qh2Var = new qh2(21, null, context);
            this.e = qh2Var;
            qh2Var.b(-1, zsb.d6, zsb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ue6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(qh2Var, rxe.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        j09 j09Var = new j09(context);
        j09Var.setText(ue6.M0(2131748920, null));
        j09Var.setTextSize(1, 14.0f);
        xtb.X(j09Var, zsb.Ji, null);
        j09Var.setProgressColor(zsb.w0(null, zsb.Ei, false));
        int i8 = zsb.Yl;
        rf0 e = rsb.e(zsb.w0(null, i8, false), 16.0f);
        ttb M = xtb.M(i8);
        ttb e2 = xtb.e(i8);
        j09Var.setBackground(e);
        xtb.j(j09Var, e, M, e2, null);
        j09Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        linearLayout.addView(j09Var, rxe.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        j09Var.setOnClickListener(new sd5(this, (byte) 11));
    }

    public final void a(mw2 mw2Var, CharSequence charSequence) {
        this.f = mw2Var;
        this.h = charSequence;
        if (mw2Var == null) {
            return;
        }
        String str = mw2Var.i;
        String str2 = mw2Var.j;
        bc0 bc0Var = this.d;
        bc0Var.j(mw2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        ara araVar = this.b;
        if (charSequence2 != null) {
            araVar.l(charSequence2, true);
        } else {
            mw2 mw2Var2 = this.f;
            araVar.l(pw2.m(0, mw2Var2.i, mw2Var2.j), false);
        }
        int i = zsb.y6;
        Integer valueOf = Integer.valueOf(i);
        ara araVar2 = this.c;
        araVar2.setTag(valueOf);
        xtb.W(araVar2, i, null);
        mw2 mw2Var3 = this.f;
        int i2 = mw2Var3.l;
        if (i2 > 0) {
            araVar2.l(ue6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            araVar2.l((CharSequence) mw2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(bc0Var);
    }

    public mw2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = (((((((((((((zsb.w0(null, zsb.J7, false) * 31) + zsb.w0(null, zsb.O7, false)) * 31) + zsb.w0(null, zsb.P7, false)) * 31) + zsb.w0(null, zsb.Q7, false)) * 31) + zsb.w0(null, zsb.R7, false)) * 31) + zsb.w0(null, zsb.S7, false)) * 31) + zsb.w0(null, zsb.T7, false)) * 31) + zsb.w0(null, zsb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                ne0 ne0Var = this.a;
                if (ne0Var != null) {
                    ne0Var.invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

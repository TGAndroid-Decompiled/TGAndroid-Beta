package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class nw5 extends FrameLayout implements xsb {
    public final ne0 a;
    public final era b;
    public final era c;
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
        this.d = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(ne0Var, vxe.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ue6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, vxe.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, vxe.l(1.0f, 0, 58));
        era eraVar = new era(context);
        this.b = eraVar;
        cub.W(eraVar, etb.G6, null);
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(15);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        eraVar.setGravity(i3 | 48);
        if (ue6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(eraVar, vxe.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        era eraVar2 = new era(context);
        this.c = eraVar2;
        eraVar2.setTextSize(13);
        if (ue6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        eraVar2.setGravity(i5 | 48);
        if (ue6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(eraVar2, vxe.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            qh2 qh2Var = new qh2(21, null, context);
            this.e = qh2Var;
            qh2Var.b(-1, etb.d6, etb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ue6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(qh2Var, vxe.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        n09 n09Var = new n09(context);
        n09Var.setText(ue6.M0(2131748920, null));
        n09Var.setTextSize(1, 14.0f);
        cub.X(n09Var, etb.Ji, null);
        n09Var.setProgressColor(etb.w0(null, etb.Ei, false));
        int i8 = etb.Yl;
        rf0 e = wsb.e(etb.w0(null, i8, false), 16.0f);
        ytb M = cub.M(i8);
        ytb e2 = cub.e(i8);
        n09Var.setBackground(e);
        cub.j(n09Var, e, M, e2, null);
        n09Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        linearLayout.addView(n09Var, vxe.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        n09Var.setOnClickListener(new sd5(this, (byte) 11));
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
        era eraVar = this.b;
        if (charSequence2 != null) {
            eraVar.l(charSequence2, true);
        } else {
            mw2 mw2Var2 = this.f;
            eraVar.l(pw2.m(0, mw2Var2.i, mw2Var2.j), false);
        }
        int i = etb.y6;
        Integer valueOf = Integer.valueOf(i);
        era eraVar2 = this.c;
        eraVar2.setTag(valueOf);
        cub.W(eraVar2, i, null);
        mw2 mw2Var3 = this.f;
        int i2 = mw2Var3.l;
        if (i2 > 0) {
            eraVar2.l(ue6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            eraVar2.l((CharSequence) mw2Var3.e.get(0), false);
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
            int w0 = (((((((((((((etb.w0(null, etb.J7, false) * 31) + etb.w0(null, etb.O7, false)) * 31) + etb.w0(null, etb.P7, false)) * 31) + etb.w0(null, etb.Q7, false)) * 31) + etb.w0(null, etb.R7, false)) * 31) + etb.w0(null, etb.S7, false)) * 31) + etb.w0(null, etb.T7, false)) * 31) + etb.w0(null, etb.U7, false);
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

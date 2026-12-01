package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class ow5 extends FrameLayout implements vsb {
    public final ne0 a;
    public final dra b;
    public final dra c;
    public final bc0 d;
    public final qh2 e;
    public mw2 f;
    public CharSequence h;
    public int n;

    public ow5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(ne0Var, uxe.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ve6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, uxe.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, uxe.l(1.0f, 0, 58));
        dra draVar = new dra(context);
        this.b = draVar;
        aub.W(draVar, ctb.G6, null);
        draVar.setTypeface(gl.o());
        draVar.setTextSize(15);
        if (ve6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        draVar.setGravity(i3 | 48);
        if (ve6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(draVar, uxe.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        dra draVar2 = new dra(context);
        this.c = draVar2;
        draVar2.setTextSize(13);
        if (ve6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        draVar2.setGravity(i5 | 48);
        if (ve6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(draVar2, uxe.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            qh2 qh2Var = new qh2(21, null, context);
            this.e = qh2Var;
            qh2Var.b(-1, ctb.d6, ctb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ve6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(qh2Var, uxe.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        m09 m09Var = new m09(context);
        m09Var.setText(ve6.M0(2131748920, null));
        m09Var.setTextSize(1, 14.0f);
        aub.X(m09Var, ctb.Ji, null);
        m09Var.setProgressColor(ctb.w0(null, ctb.Ei, false));
        int i8 = ctb.Yl;
        rf0 e = usb.e(ctb.w0(null, i8, false), 16.0f);
        wtb M = aub.M(i8);
        wtb e2 = aub.e(i8);
        m09Var.setBackground(e);
        aub.j(m09Var, e, M, e2, null);
        m09Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        linearLayout.addView(m09Var, uxe.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        m09Var.setOnClickListener(new td5(this, (byte) 11));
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
        dra draVar = this.b;
        if (charSequence2 != null) {
            draVar.l(charSequence2, true);
        } else {
            mw2 mw2Var2 = this.f;
            draVar.l(pw2.m(0, mw2Var2.i, mw2Var2.j), false);
        }
        int i = ctb.y6;
        Integer valueOf = Integer.valueOf(i);
        dra draVar2 = this.c;
        draVar2.setTag(valueOf);
        aub.W(draVar2, i, null);
        mw2 mw2Var3 = this.f;
        int i2 = mw2Var3.l;
        if (i2 > 0) {
            draVar2.l(ve6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            draVar2.l((CharSequence) mw2Var3.e.get(0), false);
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
            int w0 = (((((((((((((ctb.w0(null, ctb.J7, false) * 31) + ctb.w0(null, ctb.O7, false)) * 31) + ctb.w0(null, ctb.P7, false)) * 31) + ctb.w0(null, ctb.Q7, false)) * 31) + ctb.w0(null, ctb.R7, false)) * 31) + ctb.w0(null, ctb.S7, false)) * 31) + ctb.w0(null, ctb.T7, false)) * 31) + ctb.w0(null, ctb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                ne0 ne0Var = this.a;
                if (ne0Var != null) {
                    ne0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

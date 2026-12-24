package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class l06 extends FrameLayout implements h0c {
    public final mf0 a;
    public final xxa b;
    public final xxa c;
    public final ad0 d;
    public final yi2 e;
    public vx2 f;
    public CharSequence h;
    public int n;

    public l06(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(mf0Var, o6f.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = wi6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, o6f.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, o6f.l(1.0f, 0, 58));
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        r1c.W(xxaVar, p0c.A6, null);
        xxaVar.setTypeface(bm.o());
        xxaVar.setTextSize(15);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xxaVar.setGravity(i3 | 48);
        if (wi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(xxaVar, o6f.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        xxa xxaVar2 = new xxa(context);
        this.c = xxaVar2;
        xxaVar2.setTextSize(13);
        if (wi6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        xxaVar2.setGravity(i5 | 48);
        if (wi6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(xxaVar2, o6f.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.e = yi2Var;
            yi2Var.b(-1, p0c.X5, p0c.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = wi6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(yi2Var, o6f.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        w69 w69Var = new w69(context);
        w69Var.setText(wi6.M0(2131748846, null));
        w69Var.setTextSize(1, 14.0f);
        r1c.X(w69Var, p0c.Bi, null);
        w69Var.setProgressColor(p0c.v0(null, p0c.wi, false));
        int i8 = p0c.Ql;
        tx9 e = g0c.e(p0c.v0(null, i8, false), 16.0f);
        n1c M = r1c.M(i8);
        n1c e2 = r1c.e(i8);
        w69Var.setBackground(e);
        r1c.j(w69Var, e, M, e2, null);
        w69Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        linearLayout.addView(w69Var, o6f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        w69Var.setOnClickListener(new uf5(this, (byte) 15));
    }

    public final void a(vx2 vx2Var, CharSequence charSequence) {
        this.f = vx2Var;
        this.h = charSequence;
        if (vx2Var == null) {
            return;
        }
        String str = vx2Var.i;
        String str2 = vx2Var.j;
        ad0 ad0Var = this.d;
        ad0Var.j(vx2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        xxa xxaVar = this.b;
        if (charSequence2 != null) {
            xxaVar.l(charSequence2, true);
        } else {
            vx2 vx2Var2 = this.f;
            xxaVar.l(yx2.m(0, vx2Var2.i, vx2Var2.j), false);
        }
        int i = p0c.s6;
        Integer valueOf = Integer.valueOf(i);
        xxa xxaVar2 = this.c;
        xxaVar2.setTag(valueOf);
        r1c.W(xxaVar2, i, null);
        vx2 vx2Var3 = this.f;
        int i2 = vx2Var3.l;
        if (i2 > 0) {
            xxaVar2.l(wi6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            xxaVar2.l((CharSequence) vx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(ad0Var);
    }

    public vx2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((p0c.v0(null, p0c.D7, false) * 31) + p0c.v0(null, p0c.I7, false)) * 31) + p0c.v0(null, p0c.J7, false)) * 31) + p0c.v0(null, p0c.K7, false)) * 31) + p0c.v0(null, p0c.L7, false)) * 31) + p0c.v0(null, p0c.M7, false)) * 31) + p0c.v0(null, p0c.N7, false)) * 31) + p0c.v0(null, p0c.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                mf0 mf0Var = this.a;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

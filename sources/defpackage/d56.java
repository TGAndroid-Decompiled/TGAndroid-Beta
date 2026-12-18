package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class d56 extends FrameLayout implements c6c {
    public final xf0 a;
    public final t3b b;
    public final t3b c;
    public final ld0 d;
    public final ck2 e;
    public dz2 f;
    public CharSequence h;
    public int n;

    public d56(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(23.0f));
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(xf0Var, zdf.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = on6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, zdf.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, zdf.l(1.0f, 0, 58));
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(15);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t3bVar.setGravity(i3 | 48);
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(t3bVar, zdf.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.c = t3bVar2;
        t3bVar2.setTextSize(13);
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        t3bVar2.setGravity(i5 | 48);
        if (on6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(t3bVar2, zdf.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            ck2 ck2Var = new ck2(21, null, context);
            this.e = ck2Var;
            ck2Var.b(-1, j6c.X5, j6c.e7);
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            boolean z3 = on6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(ck2Var, zdf.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        ub9 ub9Var = new ub9(context);
        ub9Var.setText(on6.M0(2131748859, null));
        ub9Var.setTextSize(1, 14.0f);
        m7c.X(ub9Var, j6c.Bi, null);
        ub9Var.setProgressColor(j6c.v0(null, j6c.wi, false));
        int i8 = j6c.Ql;
        w2a e = b6c.e(j6c.v0(null, i8, false), 16.0f);
        i7c M = m7c.M(i8);
        i7c e2 = m7c.e(i8);
        ub9Var.setBackground(e);
        m7c.j(ub9Var, e, M, e2, null);
        ub9Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        linearLayout.addView(ub9Var, zdf.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        ub9Var.setOnClickListener(new ck5(this, (byte) 15));
    }

    public final void a(dz2 dz2Var, CharSequence charSequence) {
        this.f = dz2Var;
        this.h = charSequence;
        if (dz2Var == null) {
            return;
        }
        String str = dz2Var.i;
        String str2 = dz2Var.j;
        ld0 ld0Var = this.d;
        ld0Var.j(dz2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        t3b t3bVar = this.b;
        if (charSequence2 != null) {
            t3bVar.l(charSequence2, true);
        } else {
            dz2 dz2Var2 = this.f;
            t3bVar.l(gz2.m(0, dz2Var2.i, dz2Var2.j), false);
        }
        int i = j6c.s6;
        Integer valueOf = Integer.valueOf(i);
        t3b t3bVar2 = this.c;
        t3bVar2.setTag(valueOf);
        m7c.W(t3bVar2, i, null);
        dz2 dz2Var3 = this.f;
        int i2 = dz2Var3.l;
        if (i2 > 0) {
            t3bVar2.l(on6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            t3bVar2.l((CharSequence) dz2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(ld0Var);
    }

    public dz2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((j6c.v0(null, j6c.D7, false) * 31) + j6c.v0(null, j6c.I7, false)) * 31) + j6c.v0(null, j6c.J7, false)) * 31) + j6c.v0(null, j6c.K7, false)) * 31) + j6c.v0(null, j6c.L7, false)) * 31) + j6c.v0(null, j6c.M7, false)) * 31) + j6c.v0(null, j6c.N7, false)) * 31) + j6c.v0(null, j6c.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                xf0 xf0Var = this.a;
                if (xf0Var != null) {
                    xf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

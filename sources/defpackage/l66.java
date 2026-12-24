package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class l66 extends FrameLayout implements e8c {
    public final yg0 a;
    public final p5b b;
    public final p5b c;
    public final le0 d;
    public final fl2 e;
    public g03 f;
    public CharSequence h;
    public int n;

    public l66(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(23.0f));
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(yg0Var, mgf.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = xo6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, mgf.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, mgf.l(1.0f, 0, 58));
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(15);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        p5bVar.setGravity(i3 | 48);
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(p5bVar, mgf.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(13);
        if (xo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        p5bVar2.setGravity(i5 | 48);
        if (xo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(p5bVar2, mgf.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            fl2 fl2Var = new fl2(21, null, context);
            this.e = fl2Var;
            fl2Var.b(-1, l8c.X5, l8c.e7);
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(3);
            boolean z3 = xo6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(fl2Var, mgf.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        md9 md9Var = new md9(context);
        md9Var.setText(xo6.M0(2131748813, null));
        md9Var.setTextSize(1, 14.0f);
        n9c.X(md9Var, l8c.Bi, null);
        md9Var.setProgressColor(l8c.v0(null, l8c.wi, false));
        int i8 = l8c.Ql;
        l4a e = d8c.e(l8c.v0(null, i8, false), 16.0f);
        j9c M = n9c.M(i8);
        j9c e2 = n9c.e(i8);
        md9Var.setBackground(e);
        n9c.j(md9Var, e, M, e2, null);
        md9Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        linearLayout.addView(md9Var, mgf.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        md9Var.setOnClickListener(new e95(this, (byte) 16));
    }

    public final void a(g03 g03Var, CharSequence charSequence) {
        this.f = g03Var;
        this.h = charSequence;
        if (g03Var == null) {
            return;
        }
        String str = g03Var.i;
        String str2 = g03Var.j;
        le0 le0Var = this.d;
        le0Var.j(g03Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        p5b p5bVar = this.b;
        if (charSequence2 != null) {
            p5bVar.l(charSequence2, true);
        } else {
            g03 g03Var2 = this.f;
            p5bVar.l(j03.m(0, g03Var2.i, g03Var2.j), false);
        }
        int i = l8c.s6;
        Integer valueOf = Integer.valueOf(i);
        p5b p5bVar2 = this.c;
        p5bVar2.setTag(valueOf);
        n9c.W(p5bVar2, i, null);
        g03 g03Var3 = this.f;
        int i2 = g03Var3.l;
        if (i2 > 0) {
            p5bVar2.l(xo6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            p5bVar2.l((CharSequence) g03Var3.e.get(0), false);
        }
        this.a.setImageDrawable(le0Var);
    }

    public g03 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((l8c.v0(null, l8c.D7, false) * 31) + l8c.v0(null, l8c.I7, false)) * 31) + l8c.v0(null, l8c.J7, false)) * 31) + l8c.v0(null, l8c.K7, false)) * 31) + l8c.v0(null, l8c.L7, false)) * 31) + l8c.v0(null, l8c.M7, false)) * 31) + l8c.v0(null, l8c.N7, false)) * 31) + l8c.v0(null, l8c.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                yg0 yg0Var = this.a;
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

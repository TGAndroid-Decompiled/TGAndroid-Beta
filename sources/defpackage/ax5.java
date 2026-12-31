package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class ax5 extends FrameLayout implements tue {
    public final wf0 a;
    public final kpa b;
    public final kpa c;
    public final nd0 d;
    public final xg2 e;
    public rv2 f;
    public CharSequence h;
    public int n;

    public ax5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(23.0f));
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(wf0Var, g2i.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = rf6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, g2i.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, g2i.l(1.0f, 0, 58));
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(15);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpaVar.setGravity(i3 | 48);
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(kpaVar, g2i.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(13);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        kpaVar2.setGravity(i5 | 48);
        if (rf6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(kpaVar2, g2i.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            xg2 xg2Var = new xg2(21, null, context);
            this.e = xg2Var;
            xg2Var.b(-1, ave.X5, ave.e7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = rf6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(xg2Var, g2i.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        w09 w09Var = new w09(context);
        w09Var.setText(rf6.M0(2131748816, null));
        w09Var.setTextSize(1, 14.0f);
        bwe.X(w09Var, ave.Bi, null);
        w09Var.setProgressColor(ave.v0(null, ave.wi, false));
        int i8 = ave.Ql;
        rq9 e = sue.e(ave.v0(null, i8, false), 16.0f);
        xve M = bwe.M(i8);
        xve e2 = bwe.e(i8);
        w09Var.setBackground(e);
        bwe.j(w09Var, e, M, e2, null);
        w09Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        linearLayout.addView(w09Var, g2i.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        w09Var.setOnClickListener(new c15(this, (byte) 17));
    }

    public final void a(rv2 rv2Var, CharSequence charSequence) {
        this.f = rv2Var;
        this.h = charSequence;
        if (rv2Var == null) {
            return;
        }
        String str = rv2Var.i;
        String str2 = rv2Var.j;
        nd0 nd0Var = this.d;
        nd0Var.j(rv2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        kpa kpaVar = this.b;
        if (charSequence2 != null) {
            kpaVar.l(charSequence2, true);
        } else {
            rv2 rv2Var2 = this.f;
            kpaVar.l(uv2.m(0, rv2Var2.i, rv2Var2.j), false);
        }
        int i = ave.s6;
        Integer valueOf = Integer.valueOf(i);
        kpa kpaVar2 = this.c;
        kpaVar2.setTag(valueOf);
        bwe.W(kpaVar2, i, null);
        rv2 rv2Var3 = this.f;
        int i2 = rv2Var3.l;
        if (i2 > 0) {
            kpaVar2.l(rf6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            kpaVar2.l((CharSequence) rv2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(nd0Var);
    }

    public rv2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((ave.v0(null, ave.D7, false) * 31) + ave.v0(null, ave.I7, false)) * 31) + ave.v0(null, ave.J7, false)) * 31) + ave.v0(null, ave.K7, false)) * 31) + ave.v0(null, ave.L7, false)) * 31) + ave.v0(null, ave.M7, false)) * 31) + ave.v0(null, ave.N7, false)) * 31) + ave.v0(null, ave.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                wf0 wf0Var = this.a;
                if (wf0Var != null) {
                    wf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

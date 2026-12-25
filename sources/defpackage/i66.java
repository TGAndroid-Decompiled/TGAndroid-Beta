package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class i66 extends FrameLayout implements w6c {
    public final yg0 a;
    public final q4b b;
    public final q4b c;
    public final le0 d;
    public final dl2 e;
    public e03 f;
    public CharSequence h;
    public int n;

    public i66(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(23.0f));
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(yg0Var, eff.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = uo6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, eff.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, eff.l(1.0f, 0, 58));
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(15);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        q4bVar.setGravity(i3 | 48);
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(q4bVar, eff.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.c = q4bVar2;
        q4bVar2.setTextSize(13);
        if (uo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        q4bVar2.setGravity(i5 | 48);
        if (uo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(q4bVar2, eff.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            dl2 dl2Var = new dl2(21, null, context);
            this.e = dl2Var;
            dl2Var.b(-1, d7c.X5, d7c.e7);
            dl2Var.setDrawUnchecked(false);
            dl2Var.setDrawBackgroundAsArc(3);
            boolean z3 = uo6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(dl2Var, eff.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        mc9 mc9Var = new mc9(context);
        mc9Var.setText(uo6.M0(2131748816, null));
        mc9Var.setTextSize(1, 14.0f);
        f8c.X(mc9Var, d7c.Bi, null);
        mc9Var.setProgressColor(d7c.v0(null, d7c.wi, false));
        int i8 = d7c.Ql;
        k3a e = v6c.e(d7c.v0(null, i8, false), 16.0f);
        b8c M = f8c.M(i8);
        b8c e2 = f8c.e(i8);
        mc9Var.setBackground(e);
        f8c.j(mc9Var, e, M, e2, null);
        mc9Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        linearLayout.addView(mc9Var, eff.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        mc9Var.setOnClickListener(new w75(this, (byte) 17));
    }

    public final void a(e03 e03Var, CharSequence charSequence) {
        this.f = e03Var;
        this.h = charSequence;
        if (e03Var == null) {
            return;
        }
        String str = e03Var.i;
        String str2 = e03Var.j;
        le0 le0Var = this.d;
        le0Var.j(e03Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        q4b q4bVar = this.b;
        if (charSequence2 != null) {
            q4bVar.l(charSequence2, true);
        } else {
            e03 e03Var2 = this.f;
            q4bVar.l(h03.m(0, e03Var2.i, e03Var2.j), false);
        }
        int i = d7c.s6;
        Integer valueOf = Integer.valueOf(i);
        q4b q4bVar2 = this.c;
        q4bVar2.setTag(valueOf);
        f8c.W(q4bVar2, i, null);
        e03 e03Var3 = this.f;
        int i2 = e03Var3.l;
        if (i2 > 0) {
            q4bVar2.l(uo6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            q4bVar2.l((CharSequence) e03Var3.e.get(0), false);
        }
        this.a.setImageDrawable(le0Var);
    }

    public e03 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((d7c.v0(null, d7c.D7, false) * 31) + d7c.v0(null, d7c.I7, false)) * 31) + d7c.v0(null, d7c.J7, false)) * 31) + d7c.v0(null, d7c.K7, false)) * 31) + d7c.v0(null, d7c.L7, false)) * 31) + d7c.v0(null, d7c.M7, false)) * 31) + d7c.v0(null, d7c.N7, false)) * 31) + d7c.v0(null, d7c.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                yg0 yg0Var = this.a;
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

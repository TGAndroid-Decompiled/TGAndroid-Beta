package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class l06 extends FrameLayout implements tie {
    public final cg0 a;
    public final hua b;
    public final hua c;
    public final sd0 d;
    public final ji2 e;
    public ex2 f;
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
        this.d = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(cg0Var, nqh.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ki6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, nqh.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, nqh.l(1.0f, 0, 58));
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.A6, null);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(15);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        huaVar.setGravity(i3 | 48);
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(huaVar, nqh.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(13);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        huaVar2.setGravity(i5 | 48);
        if (ki6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(huaVar2, nqh.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            ji2 ji2Var = new ji2(21, null, context);
            this.e = ji2Var;
            ji2Var.b(-1, aje.X5, aje.e7);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ki6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(ji2Var, nqh.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        l49 l49Var = new l49(context);
        l49Var.setText(ki6.M0(2131748816, null));
        l49Var.setTextSize(1, 14.0f);
        cke.X(l49Var, aje.Bi, null);
        l49Var.setProgressColor(aje.v0(null, aje.wi, false));
        int i8 = aje.Ql;
        wu9 e = sie.e(aje.v0(null, i8, false), 16.0f);
        yje M = cke.M(i8);
        yje e2 = cke.e(i8);
        l49Var.setBackground(e);
        cke.j(l49Var, e, M, e2, null);
        l49Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        linearLayout.addView(l49Var, nqh.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        l49Var.setOnClickListener(new s35(this, (byte) 17));
    }

    public final void a(ex2 ex2Var, CharSequence charSequence) {
        this.f = ex2Var;
        this.h = charSequence;
        if (ex2Var == null) {
            return;
        }
        String str = ex2Var.i;
        String str2 = ex2Var.j;
        sd0 sd0Var = this.d;
        sd0Var.j(ex2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        hua huaVar = this.b;
        if (charSequence2 != null) {
            huaVar.l(charSequence2, true);
        } else {
            ex2 ex2Var2 = this.f;
            huaVar.l(hx2.m(0, ex2Var2.i, ex2Var2.j), false);
        }
        int i = aje.s6;
        Integer valueOf = Integer.valueOf(i);
        hua huaVar2 = this.c;
        huaVar2.setTag(valueOf);
        cke.W(huaVar2, i, null);
        ex2 ex2Var3 = this.f;
        int i2 = ex2Var3.l;
        if (i2 > 0) {
            huaVar2.l(ki6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            huaVar2.l((CharSequence) ex2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(sd0Var);
    }

    public ex2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((aje.v0(null, aje.D7, false) * 31) + aje.v0(null, aje.I7, false)) * 31) + aje.v0(null, aje.J7, false)) * 31) + aje.v0(null, aje.K7, false)) * 31) + aje.v0(null, aje.L7, false)) * 31) + aje.v0(null, aje.M7, false)) * 31) + aje.v0(null, aje.N7, false)) * 31) + aje.v0(null, aje.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                cg0 cg0Var = this.a;
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

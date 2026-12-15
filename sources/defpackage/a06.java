package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class a06 extends FrameLayout implements zxb {
    public final mf0 a;
    public final yva b;
    public final yva c;
    public final ad0 d;
    public final yi2 e;
    public yx2 f;
    public CharSequence h;
    public int n;

    public a06(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(mf0Var, l3f.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ki6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, l3f.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, l3f.l(1.0f, 0, 58));
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        izb.W(yvaVar, gyb.A6, null);
        yvaVar.setTypeface(bm.o());
        yvaVar.setTextSize(15);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yvaVar.setGravity(i3 | 48);
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(yvaVar, l3f.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        yva yvaVar2 = new yva(context);
        this.c = yvaVar2;
        yvaVar2.setTextSize(13);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        yvaVar2.setGravity(i5 | 48);
        if (ki6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(yvaVar2, l3f.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.e = yi2Var;
            yi2Var.b(-1, gyb.X5, gyb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ki6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(yi2Var, l3f.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        c59 c59Var = new c59(context);
        c59Var.setText(ki6.M0(2131748895, null));
        c59Var.setTextSize(1, 14.0f);
        izb.X(c59Var, gyb.Bi, null);
        c59Var.setProgressColor(gyb.v0(null, gyb.wi, false));
        int i8 = gyb.Ql;
        zv9 e = yxb.e(gyb.v0(null, i8, false), 16.0f);
        ezb M = izb.M(i8);
        ezb e2 = izb.e(i8);
        c59Var.setBackground(e);
        izb.j(c59Var, e, M, e2, null);
        c59Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        linearLayout.addView(c59Var, l3f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        c59Var.setOnClickListener(new tg5(this, (byte) 14));
    }

    public final void a(yx2 yx2Var, CharSequence charSequence) {
        this.f = yx2Var;
        this.h = charSequence;
        if (yx2Var == null) {
            return;
        }
        String str = yx2Var.i;
        String str2 = yx2Var.j;
        ad0 ad0Var = this.d;
        ad0Var.j(yx2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        yva yvaVar = this.b;
        if (charSequence2 != null) {
            yvaVar.l(charSequence2, true);
        } else {
            yx2 yx2Var2 = this.f;
            yvaVar.l(by2.m(0, yx2Var2.i, yx2Var2.j), false);
        }
        int i = gyb.s6;
        Integer valueOf = Integer.valueOf(i);
        yva yvaVar2 = this.c;
        yvaVar2.setTag(valueOf);
        izb.W(yvaVar2, i, null);
        yx2 yx2Var3 = this.f;
        int i2 = yx2Var3.l;
        if (i2 > 0) {
            yvaVar2.l(ki6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            yvaVar2.l((CharSequence) yx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(ad0Var);
    }

    public yx2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((gyb.v0(null, gyb.D7, false) * 31) + gyb.v0(null, gyb.I7, false)) * 31) + gyb.v0(null, gyb.J7, false)) * 31) + gyb.v0(null, gyb.K7, false)) * 31) + gyb.v0(null, gyb.L7, false)) * 31) + gyb.v0(null, gyb.M7, false)) * 31) + gyb.v0(null, gyb.N7, false)) * 31) + gyb.v0(null, gyb.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                mf0 mf0Var = this.a;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

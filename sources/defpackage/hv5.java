package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class hv5 extends FrameLayout implements tqb {
    public final df0 a;
    public final yoa b;
    public final yoa c;
    public final rc0 d;
    public final vh2 e;
    public ow2 f;
    public CharSequence h;
    public int n;

    public hv5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(23.0f));
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(df0Var, dve.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = nd6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, dve.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, dve.l(1.0f, 0, 58));
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(15);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yoaVar.setGravity(i3 | 48);
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(yoaVar, dve.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.c = yoaVar2;
        yoaVar2.setTextSize(13);
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        yoaVar2.setGravity(i5 | 48);
        if (nd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(yoaVar2, dve.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            vh2 vh2Var = new vh2(21, null, context);
            this.e = vh2Var;
            vh2Var.b(-1, brb.d6, brb.k7);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = nd6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(vh2Var, dve.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        jy8 jy8Var = new jy8(context);
        jy8Var.setText(nd6.M0(2131748896, null));
        jy8Var.setTextSize(1, 14.0f);
        asb.X(jy8Var, brb.Ji, null);
        jy8Var.setProgressColor(brb.w0(null, brb.Ei, false));
        int i8 = brb.Yl;
        hg0 e = sqb.e(brb.w0(null, i8, false), 16.0f);
        wrb M = asb.M(i8);
        wrb e2 = asb.e(i8);
        jy8Var.setBackground(e);
        asb.j(jy8Var, e, M, e2, null);
        jy8Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        linearLayout.addView(jy8Var, dve.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        jy8Var.setOnClickListener(new fc5(this, (byte) 12));
    }

    public final void a(ow2 ow2Var, CharSequence charSequence) {
        this.f = ow2Var;
        this.h = charSequence;
        if (ow2Var == null) {
            return;
        }
        String str = ow2Var.i;
        String str2 = ow2Var.j;
        rc0 rc0Var = this.d;
        rc0Var.j(ow2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        yoa yoaVar = this.b;
        if (charSequence2 != null) {
            yoaVar.l(charSequence2, true);
        } else {
            ow2 ow2Var2 = this.f;
            yoaVar.l(rw2.m(0, ow2Var2.i, ow2Var2.j), false);
        }
        int i = brb.y6;
        Integer valueOf = Integer.valueOf(i);
        yoa yoaVar2 = this.c;
        yoaVar2.setTag(valueOf);
        asb.W(yoaVar2, i, null);
        ow2 ow2Var3 = this.f;
        int i2 = ow2Var3.l;
        if (i2 > 0) {
            yoaVar2.l(nd6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            yoaVar2.l((CharSequence) ow2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(rc0Var);
    }

    public ow2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = (((((((((((((brb.w0(null, brb.J7, false) * 31) + brb.w0(null, brb.O7, false)) * 31) + brb.w0(null, brb.P7, false)) * 31) + brb.w0(null, brb.Q7, false)) * 31) + brb.w0(null, brb.R7, false)) * 31) + brb.w0(null, brb.S7, false)) * 31) + brb.w0(null, brb.T7, false)) * 31) + brb.w0(null, brb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                df0 df0Var = this.a;
                if (df0Var != null) {
                    df0Var.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

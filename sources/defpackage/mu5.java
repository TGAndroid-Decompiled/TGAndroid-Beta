package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class mu5 extends FrameLayout implements hqb {
    public final de0 a;
    public final qoa b;
    public final qoa c;
    public final rb0 d;
    public final xg2 e;
    public rv2 f;
    public CharSequence h;
    public int n;

    public mu5(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(23.0f));
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(de0Var, que.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = sc6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, que.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, que.l(1.0f, 0, 58));
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(15);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        qoaVar.setGravity(i3 | 48);
        if (sc6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(qoaVar, que.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        qoa qoaVar2 = new qoa(context);
        this.c = qoaVar2;
        qoaVar2.setTextSize(13);
        if (sc6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        qoaVar2.setGravity(i5 | 48);
        if (sc6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(qoaVar2, que.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            xg2 xg2Var = new xg2(21, null, context);
            this.e = xg2Var;
            xg2Var.b(-1, pqb.d6, pqb.k7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = sc6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(xg2Var, que.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        ay8 ay8Var = new ay8(context);
        ay8Var.setText(sc6.M0(2131748920, null));
        ay8Var.setTextSize(1, 14.0f);
        nrb.X(ay8Var, pqb.Ji, null);
        ay8Var.setProgressColor(pqb.w0(null, pqb.Ei, false));
        int i8 = pqb.Yl;
        hf0 e = gqb.e(pqb.w0(null, i8, false), 16.0f);
        jrb M = nrb.M(i8);
        jrb e2 = nrb.e(i8);
        ay8Var.setBackground(e);
        nrb.j(ay8Var, e, M, e2, null);
        ay8Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        linearLayout.addView(ay8Var, que.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        ay8Var.setOnClickListener(new qb5(this, (byte) 11));
    }

    public final void a(rv2 rv2Var, CharSequence charSequence) {
        this.f = rv2Var;
        this.h = charSequence;
        if (rv2Var == null) {
            return;
        }
        String str = rv2Var.i;
        String str2 = rv2Var.j;
        rb0 rb0Var = this.d;
        rb0Var.j(rv2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        qoa qoaVar = this.b;
        if (charSequence2 != null) {
            qoaVar.l(charSequence2, true);
        } else {
            rv2 rv2Var2 = this.f;
            qoaVar.l(uv2.m(0, rv2Var2.i, rv2Var2.j), false);
        }
        int i = pqb.y6;
        Integer valueOf = Integer.valueOf(i);
        qoa qoaVar2 = this.c;
        qoaVar2.setTag(valueOf);
        nrb.W(qoaVar2, i, null);
        rv2 rv2Var3 = this.f;
        int i2 = rv2Var3.l;
        if (i2 > 0) {
            qoaVar2.l(sc6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            qoaVar2.l((CharSequence) rv2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(rb0Var);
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
            int w0 = (((((((((((((pqb.w0(null, pqb.J7, false) * 31) + pqb.w0(null, pqb.O7, false)) * 31) + pqb.w0(null, pqb.P7, false)) * 31) + pqb.w0(null, pqb.Q7, false)) * 31) + pqb.w0(null, pqb.R7, false)) * 31) + pqb.w0(null, pqb.S7, false)) * 31) + pqb.w0(null, pqb.T7, false)) * 31) + pqb.w0(null, pqb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                de0 de0Var = this.a;
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class d66 extends FrameLayout implements hrd {
    public final vg0 a;
    public final i5b b;
    public final i5b c;
    public final je0 d;
    public final wk2 e;
    public yz2 f;
    public CharSequence h;
    public int n;

    public d66(Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        this.d = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(vg0Var, tzg.d(46, 46.0f, i | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = qo6.a0;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 72;
        }
        addView(linearLayout, tzg.d(-1, -1.0f, 119, i2, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, tzg.l(1.0f, 0, 58));
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        qsd.W(i5bVar, ord.A6, null);
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(15);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        i5bVar.setGravity(i3 | 48);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout.addView(i5bVar, tzg.d(-1, 20.0f, i4 | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        i5b i5bVar2 = new i5b(context);
        this.c = i5bVar2;
        i5bVar2.setTextSize(13);
        if (qo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        i5bVar2.setGravity(i5 | 48);
        if (qo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        frameLayout.addView(i5bVar2, tzg.d(-1, 20.0f, i6 | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            wk2 wk2Var = new wk2(21, null, context);
            this.e = wk2Var;
            wk2Var.b(-1, ord.X5, ord.e7);
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(3);
            boolean z3 = qo6.a0;
            int i7 = (z3 ? 5 : 3) | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 40.0f;
            }
            addView(wk2Var, tzg.d(24, 24.0f, i7, f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        id9 id9Var = new id9(context);
        id9Var.setText(qo6.M0(2131748816, null));
        id9Var.setTextSize(1, 14.0f);
        qsd.X(id9Var, ord.Bi, null);
        id9Var.setProgressColor(ord.v0(null, ord.wi, false));
        int i8 = ord.Ql;
        e4a e = grd.e(ord.v0(null, i8, false), 16.0f);
        msd M = qsd.M(i8);
        msd e2 = qsd.e(i8);
        id9Var.setBackground(e);
        qsd.j(id9Var, e, M, e2, null);
        id9Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        linearLayout.addView(id9Var, tzg.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        id9Var.setOnClickListener(new t75(this, (byte) 17));
    }

    public final void a(yz2 yz2Var, CharSequence charSequence) {
        this.f = yz2Var;
        this.h = charSequence;
        if (yz2Var == null) {
            return;
        }
        String str = yz2Var.i;
        String str2 = yz2Var.j;
        je0 je0Var = this.d;
        je0Var.j(yz2Var.a, str, str2, null);
        CharSequence charSequence2 = this.h;
        i5b i5bVar = this.b;
        if (charSequence2 != null) {
            i5bVar.l(charSequence2, true);
        } else {
            yz2 yz2Var2 = this.f;
            i5bVar.l(b03.m(0, yz2Var2.i, yz2Var2.j), false);
        }
        int i = ord.s6;
        Integer valueOf = Integer.valueOf(i);
        i5b i5bVar2 = this.c;
        i5bVar2.setTag(valueOf);
        qsd.W(i5bVar2, i, null);
        yz2 yz2Var3 = this.f;
        int i2 = yz2Var3.l;
        if (i2 > 0) {
            i5bVar2.l(qo6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            i5bVar2.l((CharSequence) yz2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(je0Var);
    }

    public yz2 getContact() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = (((((((((((((ord.v0(null, ord.D7, false) * 31) + ord.v0(null, ord.I7, false)) * 31) + ord.v0(null, ord.J7, false)) * 31) + ord.v0(null, ord.K7, false)) * 31) + ord.v0(null, ord.L7, false)) * 31) + ord.v0(null, ord.M7, false)) * 31) + ord.v0(null, ord.N7, false)) * 31) + ord.v0(null, ord.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                vg0 vg0Var = this.a;
                if (vg0Var != null) {
                    vg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

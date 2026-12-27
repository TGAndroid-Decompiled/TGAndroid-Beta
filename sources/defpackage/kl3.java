package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class kl3 extends e11 {
    public final jl3 R1;
    public final q91 S1;
    public final sa7 T1;
    public l91 U1;
    public final gf5[] V1;
    public final al2[] W1;
    public final LinearLayout X1;
    public final i91 Y1;
    public final long Z1;
    public final ba1 a2;

    public kl3(x91 x91Var, q91 q91Var, ba1 ba1Var, sa7 sa7Var) {
        super((e) x91Var, false, !ba1Var.h(), (krd) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new gf5[8];
        this.W1 = new al2[8];
        this.T1 = sa7Var;
        this.S1 = q91Var;
        this.a2 = ba1Var;
        this.Z1 = q91Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = x91Var.getParentActivity();
        D();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        jl3 jl3Var = new jl3(getContext(), q91Var.a, sa7Var);
        this.R1 = jl3Var;
        linearLayout.addView(jl3Var, tzg.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        al2 al2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = qo6.M0(2131748402, str2);
                i = ord.Uj;
            } else if (i3 == r6) {
                M0 = qo6.M0(2131748398, str2);
                i = ord.Qj;
            } else if (i3 == 2) {
                M0 = qo6.M0(2131748407, str2);
                i = ord.Rj;
            } else if (i3 == 3) {
                M0 = qo6.M0(2131748404, str2);
                i = ord.Sj;
            } else if (i3 == 4) {
                M0 = qo6.M0(2131748414, str2);
                i = ord.Vj;
            } else if (i3 == 5) {
                M0 = qo6.M0(2131748400, str2);
                i = ord.Wj;
            } else if (i3 == 7) {
                M0 = qo6.M0(2131748399, str2);
                i = ord.Xj;
            } else {
                M0 = qo6.M0(2131748405, str2);
                i = ord.Yj;
            }
            String str3 = M0;
            int i4 = i;
            r91 r91Var = (r91) q91Var.d.get(i3);
            if (r91Var != null) {
                j = r91Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            gf5[] gf5VarArr = this.V1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(an.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                gf5VarArr[i3] = obj;
                gf5 gf5Var = this.V1[i3];
                gf5Var.d = j;
                gf5Var.a = i4;
                al2 al2Var2 = new al2(4, 21, null, parentActivity, false);
                al2Var2.setTag(Integer.valueOf(i3));
                al2Var2.setBackgroundDrawable(ord.L0(false));
                this.X1.addView(al2Var2, tzg.o(-1, 50));
                al2Var2.e(str3, an.j0(j, false, false), true, true, false);
                if (al2Var2.getTextView() != null) {
                    qsd.X(al2Var2.getTextView(), ord.d5, null);
                } else {
                    al2Var2.setTextColor(ord.v0(null, ord.d5, false));
                }
                int i6 = ord.e7;
                wk2 wk2Var = al2Var2.r;
                if (wk2Var != null) {
                    wk2Var.b(i4, i4, i6);
                }
                al2Var2.setOnClickListener(new qk3(this, ba1Var, (byte) 1));
                this.W1[i3] = al2Var2;
                al2Var = al2Var2;
                str = null;
            } else {
                str = str2;
                gf5VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (al2Var != null) {
            al2Var.setNeedDivider(false);
        }
        jl3 jl3Var2 = this.R1;
        gf5[] gf5VarArr2 = this.V1;
        jl3Var2.b = gf5VarArr2;
        jl3Var2.J = ba1Var;
        jl3Var2.invalidate();
        jl3Var2.c = new float[gf5VarArr2.length];
        jl3Var2.d = new float[gf5VarArr2.length];
        jl3Var2.e = new float[gf5VarArr2.length];
        jl3Var2.c(false);
        if (jl3Var2.H > 1) {
            jl3Var2.f = 0.0f;
        } else {
            jl3Var2.f = 1.0f;
        }
        i91 i91Var = new i91(this, getContext(), x91Var);
        this.Y1 = i91Var;
        int M = an.M(80.0f);
        if (i91Var.x == null) {
            i91Var.w = M;
            int i7 = 0;
            while (true) {
                fpe fpeVar = i91Var.n;
                if (i7 >= fpeVar.getViewPages().length) {
                    break;
                }
                oo9 a = i91Var.a(fpeVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Y1.setCacheModel(ba1Var);
        this.Y1.setDelegate(new sl2(this, ba1Var, (byte) 23));
        y01 y01Var = this.s1;
        if (y01Var != null) {
            y01Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, tzg.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        return new zc(this, (byte) 4);
    }

    @Override
    public final CharSequence F0() {
        return this.q1.getMessagesController().e1(this.Z1);
    }

    @Override
    public final void L0(b6b b6bVar) {
        this.m1.l(new ts2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            b6bVar.addView(this.U1, tzg.e(-1, 72, 80));
        }
    }

    public final void U0() {
        l91 l91Var = new l91(getContext());
        this.U1 = l91Var;
        l91Var.a.setOnClickListener(new pk3(this, (byte) 1));
        jl3 jl3Var = this.R1;
        if (jl3Var != null) {
            this.U1.a(jl3Var.a(), true);
        }
    }
}

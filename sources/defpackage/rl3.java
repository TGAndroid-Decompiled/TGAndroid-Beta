package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class rl3 extends k11 {
    public final ql3 R1;
    public final w91 S1;
    public final ab7 T1;
    public r91 U1;
    public final of5[] V1;
    public final jl2[] W1;
    public final LinearLayout X1;
    public final o91 Y1;
    public final long Z1;
    public final ha1 a2;

    public rl3(da1 da1Var, w91 w91Var, ha1 ha1Var, ab7 ab7Var) {
        super((e) da1Var, false, !ha1Var.h(), (h8c) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new of5[8];
        this.W1 = new jl2[8];
        this.T1 = ab7Var;
        this.S1 = w91Var;
        this.a2 = ha1Var;
        this.Z1 = w91Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = da1Var.getParentActivity();
        E();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        ql3 ql3Var = new ql3(getContext(), w91Var.a, ab7Var);
        this.R1 = ql3Var;
        linearLayout.addView(ql3Var, mgf.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        jl2 jl2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = xo6.M0(2131748399, str2);
                i = l8c.Uj;
            } else if (i3 == r6) {
                M0 = xo6.M0(2131748395, str2);
                i = l8c.Qj;
            } else if (i3 == 2) {
                M0 = xo6.M0(2131748404, str2);
                i = l8c.Rj;
            } else if (i3 == 3) {
                M0 = xo6.M0(2131748401, str2);
                i = l8c.Sj;
            } else if (i3 == 4) {
                M0 = xo6.M0(2131748411, str2);
                i = l8c.Vj;
            } else if (i3 == 5) {
                M0 = xo6.M0(2131748397, str2);
                i = l8c.Wj;
            } else if (i3 == 7) {
                M0 = xo6.M0(2131748396, str2);
                i = l8c.Xj;
            } else {
                M0 = xo6.M0(2131748402, str2);
                i = l8c.Yj;
            }
            String str3 = M0;
            int i4 = i;
            x91 x91Var = (x91) w91Var.d.get(i3);
            if (x91Var != null) {
                j = x91Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            of5[] of5VarArr = this.V1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(cn.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                of5VarArr[i3] = obj;
                of5 of5Var = this.V1[i3];
                of5Var.d = j;
                of5Var.a = i4;
                jl2 jl2Var2 = new jl2(4, 21, null, parentActivity, false);
                jl2Var2.setTag(Integer.valueOf(i3));
                jl2Var2.setBackgroundDrawable(l8c.L0(false));
                this.X1.addView(jl2Var2, mgf.o(-1, 50));
                jl2Var2.e(str3, cn.j0(j, false, false), true, true, false);
                if (jl2Var2.getTextView() != null) {
                    n9c.X(jl2Var2.getTextView(), l8c.d5, null);
                } else {
                    jl2Var2.setTextColor(l8c.v0(null, l8c.d5, false));
                }
                int i6 = l8c.e7;
                fl2 fl2Var = jl2Var2.r;
                if (fl2Var != null) {
                    fl2Var.b(i4, i4, i6);
                }
                jl2Var2.setOnClickListener(new yk3(this, ha1Var, (byte) 1));
                this.W1[i3] = jl2Var2;
                jl2Var = jl2Var2;
                str = null;
            } else {
                str = str2;
                of5VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (jl2Var != null) {
            jl2Var.setNeedDivider(false);
        }
        ql3 ql3Var2 = this.R1;
        of5[] of5VarArr2 = this.V1;
        ql3Var2.b = of5VarArr2;
        ql3Var2.J = ha1Var;
        ql3Var2.invalidate();
        ql3Var2.c = new float[of5VarArr2.length];
        ql3Var2.d = new float[of5VarArr2.length];
        ql3Var2.e = new float[of5VarArr2.length];
        ql3Var2.c(false);
        if (ql3Var2.H > 1) {
            ql3Var2.f = 0.0f;
        } else {
            ql3Var2.f = 1.0f;
        }
        o91 o91Var = new o91(this, getContext(), da1Var);
        this.Y1 = o91Var;
        int M = cn.M(80.0f);
        if (o91Var.x == null) {
            o91Var.w = M;
            int i7 = 0;
            while (true) {
                z5d z5dVar = o91Var.n;
                if (i7 >= z5dVar.getViewPages().length) {
                    break;
                }
                uo9 a = o91Var.a(z5dVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Y1.setCacheModel(ha1Var);
        this.Y1.setDelegate(new bm2(this, ha1Var, (byte) 23));
        e11 e11Var = this.s1;
        if (e11Var != null) {
            e11Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, mgf.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        return new j01(this, (byte) 1);
    }

    @Override
    public final CharSequence F0() {
        return this.q1.getMessagesController().d1(this.Z1);
    }

    @Override
    public final void L0(i6b i6bVar) {
        this.m1.l(new bt2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            i6bVar.addView(this.U1, mgf.e(-1, 72, 80));
        }
    }

    public final void U0() {
        r91 r91Var = new r91(getContext());
        this.U1 = r91Var;
        r91Var.a.setOnClickListener(new xk3(this, (byte) 1));
        ql3 ql3Var = this.R1;
        if (ql3Var != null) {
            this.U1.a(ql3Var.a(), true);
        }
    }
}

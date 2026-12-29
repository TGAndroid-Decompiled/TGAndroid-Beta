package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class oi3 extends d01 {
    public final ni3 R1;
    public final m81 S1;
    public final c57 T1;
    public h81 U1;
    public final eb5[] V1;
    public final oi2[] W1;
    public final LinearLayout X1;
    public final e81 Y1;
    public final long Z1;
    public final x81 a2;

    public oi3(t81 t81Var, m81 m81Var, x81 x81Var, c57 c57Var) {
        super((e) t81Var, false, !x81Var.h(), (ule) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new eb5[8];
        this.W1 = new oi2[8];
        this.T1 = c57Var;
        this.S1 = m81Var;
        this.a2 = x81Var;
        this.Z1 = m81Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = t81Var.getParentActivity();
        D();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        ni3 ni3Var = new ni3(getContext(), m81Var.a, c57Var);
        this.R1 = ni3Var;
        linearLayout.addView(ni3Var, euh.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        oi2 oi2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = fj6.M0(2131748399, str2);
                i = yle.Uj;
            } else if (i3 == r6) {
                M0 = fj6.M0(2131748365, str2);
                i = yle.Qj;
            } else if (i3 == 2) {
                M0 = fj6.M0(2131748404, str2);
                i = yle.Rj;
            } else if (i3 == 3) {
                M0 = fj6.M0(2131748401, str2);
                i = yle.Sj;
            } else if (i3 == 4) {
                M0 = fj6.M0(2131748411, str2);
                i = yle.Vj;
            } else if (i3 == 5) {
                M0 = fj6.M0(2131748397, str2);
                i = yle.Wj;
            } else if (i3 == 7) {
                M0 = fj6.M0(2131748396, str2);
                i = yle.Xj;
            } else {
                M0 = fj6.M0(2131748402, str2);
                i = yle.Yj;
            }
            String str3 = M0;
            int i4 = i;
            n81 n81Var = (n81) m81Var.d.get(i3);
            if (n81Var != null) {
                j = n81Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            eb5[] eb5VarArr = this.V1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(nm.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                eb5VarArr[i3] = obj;
                eb5 eb5Var = this.V1[i3];
                eb5Var.d = j;
                eb5Var.a = i4;
                oi2 oi2Var2 = new oi2(4, 21, null, parentActivity, false);
                oi2Var2.setTag(Integer.valueOf(i3));
                oi2Var2.setBackgroundDrawable(yle.L0(false));
                this.X1.addView(oi2Var2, euh.o(-1, 50));
                oi2Var2.e(str3, nm.j0(j, false, false), true, true, false);
                if (oi2Var2.getTextView() != null) {
                    ane.X(oi2Var2.getTextView(), yle.d5, null);
                } else {
                    oi2Var2.setTextColor(yle.v0(null, yle.d5, false));
                }
                int i6 = yle.e7;
                ki2 ki2Var = oi2Var2.r;
                if (ki2Var != null) {
                    ki2Var.b(i4, i4, i6);
                }
                oi2Var2.setOnClickListener(new vh3(this, x81Var, (byte) 1));
                this.W1[i3] = oi2Var2;
                oi2Var = oi2Var2;
                str = null;
            } else {
                str = str2;
                eb5VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (oi2Var != null) {
            oi2Var.setNeedDivider(false);
        }
        ni3 ni3Var2 = this.R1;
        eb5[] eb5VarArr2 = this.V1;
        ni3Var2.b = eb5VarArr2;
        ni3Var2.J = x81Var;
        ni3Var2.invalidate();
        ni3Var2.c = new float[eb5VarArr2.length];
        ni3Var2.d = new float[eb5VarArr2.length];
        ni3Var2.e = new float[eb5VarArr2.length];
        ni3Var2.c(false);
        if (ni3Var2.H > 1) {
            ni3Var2.f = 0.0f;
        } else {
            ni3Var2.f = 1.0f;
        }
        e81 e81Var = new e81(this, getContext(), t81Var);
        this.Y1 = e81Var;
        int M = nm.M(80.0f);
        if (e81Var.x == null) {
            e81Var.w = M;
            int i7 = 0;
            while (true) {
                qjf qjfVar = e81Var.n;
                if (i7 >= qjfVar.getViewPages().length) {
                    break;
                }
                ch9 a = e81Var.a(qjfVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Y1.setCacheModel(x81Var);
        this.Y1.setDelegate(new c57(this, x81Var, false, (byte) 25));
        yz0 yz0Var = this.s1;
        if (yz0Var != null) {
            yz0Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, euh.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        return new vc(this, (byte) 5);
    }

    @Override
    public final CharSequence F0() {
        return this.q1.getMessagesController().e1(this.Z1);
    }

    @Override
    public final void L0(uwa uwaVar) {
        this.m1.l(new fq2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            uwaVar.addView(this.U1, euh.e(-1, 72, 80));
        }
    }

    public final void U0() {
        h81 h81Var = new h81(getContext());
        this.U1 = h81Var;
        h81Var.a.setOnClickListener(new uh3(this, (byte) 1));
        ni3 ni3Var = this.R1;
        if (ni3Var != null) {
            this.U1.a(ni3Var.a(), true);
        }
    }
}

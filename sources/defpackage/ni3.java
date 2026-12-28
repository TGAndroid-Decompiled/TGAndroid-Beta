package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class ni3 extends d01 {
    public final mi3 R1;
    public final l81 S1;
    public final v37 T1;
    public g81 U1;
    public final cb5[] V1;
    public final ni2[] W1;
    public final LinearLayout X1;
    public final d81 Y1;
    public final long Z1;
    public final w81 a2;

    public ni3(s81 s81Var, l81 l81Var, w81 w81Var, v37 v37Var) {
        super((e) s81Var, false, !w81Var.h(), (wie) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new cb5[8];
        this.W1 = new ni2[8];
        this.T1 = v37Var;
        this.S1 = l81Var;
        this.a2 = w81Var;
        this.Z1 = l81Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = s81Var.getParentActivity();
        D();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        mi3 mi3Var = new mi3(getContext(), l81Var.a, v37Var);
        this.R1 = mi3Var;
        linearLayout.addView(mi3Var, nqh.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ni2 ni2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = ki6.M0(2131748402, str2);
                i = aje.Uj;
            } else if (i3 == r6) {
                M0 = ki6.M0(2131748398, str2);
                i = aje.Qj;
            } else if (i3 == 2) {
                M0 = ki6.M0(2131748407, str2);
                i = aje.Rj;
            } else if (i3 == 3) {
                M0 = ki6.M0(2131748404, str2);
                i = aje.Sj;
            } else if (i3 == 4) {
                M0 = ki6.M0(2131748414, str2);
                i = aje.Vj;
            } else if (i3 == 5) {
                M0 = ki6.M0(2131748400, str2);
                i = aje.Wj;
            } else if (i3 == 7) {
                M0 = ki6.M0(2131748399, str2);
                i = aje.Xj;
            } else {
                M0 = ki6.M0(2131748405, str2);
                i = aje.Yj;
            }
            String str3 = M0;
            int i4 = i;
            m81 m81Var = (m81) l81Var.d.get(i3);
            if (m81Var != null) {
                j = m81Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            cb5[] cb5VarArr = this.V1;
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
                cb5VarArr[i3] = obj;
                cb5 cb5Var = this.V1[i3];
                cb5Var.d = j;
                cb5Var.a = i4;
                ni2 ni2Var2 = new ni2(4, 21, null, parentActivity, false);
                ni2Var2.setTag(Integer.valueOf(i3));
                ni2Var2.setBackgroundDrawable(aje.L0(false));
                this.X1.addView(ni2Var2, nqh.o(-1, 50));
                ni2Var2.e(str3, nm.j0(j, false, false), true, true, false);
                if (ni2Var2.getTextView() != null) {
                    cke.X(ni2Var2.getTextView(), aje.d5, null);
                } else {
                    ni2Var2.setTextColor(aje.v0(null, aje.d5, false));
                }
                int i6 = aje.e7;
                ji2 ji2Var = ni2Var2.r;
                if (ji2Var != null) {
                    ji2Var.b(i4, i4, i6);
                }
                ni2Var2.setOnClickListener(new uh3(this, w81Var, (byte) 1));
                this.W1[i3] = ni2Var2;
                ni2Var = ni2Var2;
                str = null;
            } else {
                str = str2;
                cb5VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ni2Var != null) {
            ni2Var.setNeedDivider(false);
        }
        mi3 mi3Var2 = this.R1;
        cb5[] cb5VarArr2 = this.V1;
        mi3Var2.b = cb5VarArr2;
        mi3Var2.J = w81Var;
        mi3Var2.invalidate();
        mi3Var2.c = new float[cb5VarArr2.length];
        mi3Var2.d = new float[cb5VarArr2.length];
        mi3Var2.e = new float[cb5VarArr2.length];
        mi3Var2.c(false);
        if (mi3Var2.H > 1) {
            mi3Var2.f = 0.0f;
        } else {
            mi3Var2.f = 1.0f;
        }
        d81 d81Var = new d81(this, getContext(), s81Var);
        this.Y1 = d81Var;
        int M = nm.M(80.0f);
        if (d81Var.x == null) {
            d81Var.w = M;
            int i7 = 0;
            while (true) {
                tff tffVar = d81Var.n;
                if (i7 >= tffVar.getViewPages().length) {
                    break;
                }
                kf9 a = d81Var.a(tffVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Y1.setCacheModel(w81Var);
        this.Y1.setDelegate(new v37(this, w81Var, false, (byte) 25));
        yz0 yz0Var = this.s1;
        if (yz0Var != null) {
            yz0Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, nqh.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 5);
    }

    @Override
    public final CharSequence F0() {
        return this.q1.getMessagesController().e1(this.Z1);
    }

    @Override
    public final void L0(zua zuaVar) {
        this.m1.l(new eq2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            zuaVar.addView(this.U1, nqh.e(-1, 72, 80));
        }
    }

    public final void U0() {
        g81 g81Var = new g81(getContext());
        this.U1 = g81Var;
        g81Var.a.setOnClickListener(new th3(this, (byte) 1));
        mi3 mi3Var = this.R1;
        if (mi3Var != null) {
            this.U1.a(mi3Var.a(), true);
        }
    }
}

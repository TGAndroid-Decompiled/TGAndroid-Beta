package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class hh3 extends rz0 {
    public final gh3 O1;
    public final x71 P1;
    public final e27 Q1;
    public s71 R1;
    public final r75[] S1;
    public final ni2[] T1;
    public final LinearLayout U1;
    public final p71 V1;
    public final long W1;
    public final h81 X1;

    public hh3(d81 d81Var, x71 x71Var, h81 h81Var, e27 e27Var) {
        super((e) d81Var, false, !h81Var.h(), (nvb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new r75[8];
        this.T1 = new ni2[8];
        this.Q1 = e27Var;
        this.P1 = x71Var;
        this.X1 = h81Var;
        this.W1 = x71Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = d81Var.getParentActivity();
        F();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        gh3 gh3Var = new gh3(getContext(), x71Var.a, e27Var);
        this.O1 = gh3Var;
        linearLayout.addView(gh3Var, n0f.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ni2 ni2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = fg6.M0(2131748507, str2);
                i = svb.ak;
            } else if (i3 == r6) {
                M0 = fg6.M0(2131748503, str2);
                i = svb.Wj;
            } else if (i3 == 2) {
                M0 = fg6.M0(2131748512, str2);
                i = svb.Xj;
            } else if (i3 == 3) {
                M0 = fg6.M0(2131748509, str2);
                i = svb.Yj;
            } else if (i3 == 4) {
                M0 = fg6.M0(2131748519, str2);
                i = svb.bk;
            } else if (i3 == 5) {
                M0 = fg6.M0(2131748505, str2);
                i = svb.ck;
            } else if (i3 == 7) {
                M0 = fg6.M0(2131748504, str2);
                i = svb.dk;
            } else {
                M0 = fg6.M0(2131748510, str2);
                i = svb.ek;
            }
            String str3 = M0;
            int i4 = i;
            y71 y71Var = (y71) x71Var.d.get(i3);
            Activity activity = parentActivity;
            if (y71Var != null) {
                j = y71Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            r75[] r75VarArr = this.S1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(ul.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                r75VarArr[i3] = obj;
                r75 r75Var = this.S1[i3];
                r75Var.d = j;
                r75Var.a = i4;
                parentActivity = activity;
                ni2 ni2Var2 = new ni2(parentActivity, 4, 21, false, null);
                ni2Var2.setTag(Integer.valueOf(i3));
                ni2Var2.setBackgroundDrawable(svb.M0(false));
                this.U1.addView(ni2Var2, n0f.o(-1, 50));
                ni2Var2.e(str3, ul.j0(j, false, false), true, true, false);
                if (ni2Var2.getTextView() != null) {
                    qwb.X(ni2Var2.getTextView(), svb.j5, null);
                } else {
                    ni2Var2.setTextColor(svb.x0(null, svb.j5, false));
                }
                int i6 = svb.k7;
                ii2 ii2Var = ni2Var2.r;
                if (ii2Var != null) {
                    ii2Var.b(i4, i4, i6);
                }
                ni2Var2.setOnClickListener(new og3(this, h81Var, (byte) 1));
                this.T1[i3] = ni2Var2;
                ni2Var = ni2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                r75VarArr[i3] = str;
                this.T1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ni2Var != null) {
            ni2Var.setNeedDivider(false);
        }
        gh3 gh3Var2 = this.O1;
        r75[] r75VarArr2 = this.S1;
        gh3Var2.b = r75VarArr2;
        gh3Var2.G = h81Var;
        gh3Var2.invalidate();
        gh3Var2.c = new float[r75VarArr2.length];
        gh3Var2.d = new float[r75VarArr2.length];
        gh3Var2.e = new float[r75VarArr2.length];
        gh3Var2.c(false);
        if (gh3Var2.E > 1) {
            gh3Var2.f = 0.0f;
        } else {
            gh3Var2.f = 1.0f;
        }
        p71 p71Var = new p71(this, getContext(), d81Var);
        this.V1 = p71Var;
        int M = ul.M(80.0f);
        if (p71Var.x == null) {
            p71Var.w = M;
            int i7 = 0;
            while (true) {
                tqc tqcVar = p71Var.n;
                if (i7 >= tqcVar.getViewPages().length) {
                    break;
                }
                ce9 a = p71Var.a(tqcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.V1.setCacheModel(h81Var);
        this.V1.setDelegate(new e27(this, h81Var, (byte) 21));
        lz0 lz0Var = this.p1;
        if (lz0Var != null) {
            lz0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, n0f.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        return new ry0(this, (byte) 1);
    }

    @Override
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override
    public final void K0(kua kuaVar) {
        this.j1.j(new lq2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            kuaVar.addView(this.R1, n0f.e(-1, 72, 80));
        }
    }

    public final void T0() {
        s71 s71Var = new s71(getContext());
        this.R1 = s71Var;
        s71Var.a.setOnClickListener(new x91(this, (byte) 29));
        gh3 gh3Var = this.O1;
        if (gh3Var != null) {
            this.R1.a(gh3Var.a(), true);
        }
    }
}

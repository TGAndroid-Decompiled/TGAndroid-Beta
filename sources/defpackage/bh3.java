package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class bh3 extends mz0 {
    public final ah3 O1;
    public final s71 P1;
    public final y17 Q1;
    public n71 R1;
    public final l75[] S1;
    public final ii2[] T1;
    public final LinearLayout U1;
    public final k71 V1;
    public final long W1;
    public final c81 X1;

    public bh3(y71 y71Var, s71 s71Var, c81 c81Var, y17 y17Var) {
        super((e) y71Var, false, !c81Var.h(), (hvb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new l75[8];
        this.T1 = new ii2[8];
        this.Q1 = y17Var;
        this.P1 = s71Var;
        this.X1 = c81Var;
        this.W1 = s71Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = y71Var.getParentActivity();
        F();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        ah3 ah3Var = new ah3(getContext(), s71Var.a, y17Var);
        this.O1 = ah3Var;
        linearLayout.addView(ah3Var, j0f.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ii2 ii2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = ag6.M0(2131748506, str2);
                i = lvb.ck;
            } else if (i3 == r6) {
                M0 = ag6.M0(2131748502, str2);
                i = lvb.Yj;
            } else if (i3 == 2) {
                M0 = ag6.M0(2131748511, str2);
                i = lvb.Zj;
            } else if (i3 == 3) {
                M0 = ag6.M0(2131748508, str2);
                i = lvb.ak;
            } else if (i3 == 4) {
                M0 = ag6.M0(2131748518, str2);
                i = lvb.dk;
            } else if (i3 == 5) {
                M0 = ag6.M0(2131748504, str2);
                i = lvb.ek;
            } else if (i3 == 7) {
                M0 = ag6.M0(2131748503, str2);
                i = lvb.fk;
            } else {
                M0 = ag6.M0(2131748509, str2);
                i = lvb.gk;
            }
            String str3 = M0;
            int i4 = i;
            t71 t71Var = (t71) s71Var.d.get(i3);
            Activity activity = parentActivity;
            if (t71Var != null) {
                j = t71Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            l75[] l75VarArr = this.S1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(pl.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                l75VarArr[i3] = obj;
                l75 l75Var = this.S1[i3];
                l75Var.d = j;
                l75Var.a = i4;
                parentActivity = activity;
                ii2 ii2Var2 = new ii2(parentActivity, 4, 21, false, null);
                ii2Var2.setTag(Integer.valueOf(i3));
                ii2Var2.setBackgroundDrawable(lvb.L0(false));
                this.U1.addView(ii2Var2, j0f.o(-1, 50));
                ii2Var2.e(str3, pl.j0(j, false, false), true, true, false);
                if (ii2Var2.getTextView() != null) {
                    jwb.X(ii2Var2.getTextView(), lvb.j5, null);
                } else {
                    ii2Var2.setTextColor(lvb.w0(null, lvb.j5, false));
                }
                int i6 = lvb.k7;
                di2 di2Var = ii2Var2.r;
                if (di2Var != null) {
                    di2Var.b(i4, i4, i6);
                }
                ii2Var2.setOnClickListener(new ig3(this, c81Var, (byte) 1));
                this.T1[i3] = ii2Var2;
                ii2Var = ii2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                l75VarArr[i3] = str;
                this.T1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ii2Var != null) {
            ii2Var.setNeedDivider(false);
        }
        ah3 ah3Var2 = this.O1;
        l75[] l75VarArr2 = this.S1;
        ah3Var2.b = l75VarArr2;
        ah3Var2.G = c81Var;
        ah3Var2.invalidate();
        ah3Var2.c = new float[l75VarArr2.length];
        ah3Var2.d = new float[l75VarArr2.length];
        ah3Var2.e = new float[l75VarArr2.length];
        ah3Var2.c(false);
        if (ah3Var2.E > 1) {
            ah3Var2.f = 0.0f;
        } else {
            ah3Var2.f = 1.0f;
        }
        k71 k71Var = new k71(this, getContext(), y71Var);
        this.V1 = k71Var;
        int M = pl.M(80.0f);
        if (k71Var.x == null) {
            k71Var.w = M;
            int i7 = 0;
            while (true) {
                mqc mqcVar = k71Var.n;
                if (i7 >= mqcVar.getViewPages().length) {
                    break;
                }
                td9 a = k71Var.a(mqcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.V1.setCacheModel(c81Var);
        this.V1.setDelegate(new y17(this, c81Var, (byte) 22));
        gz0 gz0Var = this.p1;
        if (gz0Var != null) {
            gz0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, j0f.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        return new my0(this, (byte) 1);
    }

    @Override
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override
    public final void K0(bua buaVar) {
        this.j1.j(new hq2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            buaVar.addView(this.R1, j0f.e(-1, 72, 80));
        }
    }

    public final void T0() {
        n71 n71Var = new n71(getContext());
        this.R1 = n71Var;
        n71Var.a.setOnClickListener(new s91(this, (byte) 29));
        ah3 ah3Var = this.O1;
        if (ah3Var != null) {
            this.R1.a(ah3Var.a(), true);
        }
    }
}

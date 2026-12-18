package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class nk3 extends k01 {
    public final mk3 R1;
    public final w81 S1;
    public final yk2 T1;
    public r81 U1;
    public final fe5[] V1;
    public final gk2[] W1;
    public final LinearLayout X1;
    public final o81 Y1;
    public final long Z1;
    public final g91 a2;

    public nk3(c91 c91Var, w81 w81Var, g91 g91Var, yk2 yk2Var) {
        super((e) c91Var, false, !g91Var.h(), (f6c) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new fe5[8];
        this.W1 = new gk2[8];
        this.T1 = yk2Var;
        this.S1 = w81Var;
        this.a2 = g91Var;
        this.Z1 = w81Var.a;
        this.s0 = false;
        R0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = c91Var.getParentActivity();
        D();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        mk3 mk3Var = new mk3(getContext(), w81Var.a, yk2Var);
        this.R1 = mk3Var;
        linearLayout.addView(mk3Var, zdf.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        gk2 gk2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = on6.M0(2131748445, str2);
                i = j6c.Uj;
            } else if (i3 == r6) {
                M0 = on6.M0(2131748441, str2);
                i = j6c.Qj;
            } else if (i3 == 2) {
                M0 = on6.M0(2131748450, str2);
                i = j6c.Rj;
            } else if (i3 == 3) {
                M0 = on6.M0(2131748447, str2);
                i = j6c.Sj;
            } else if (i3 == 4) {
                M0 = on6.M0(2131748457, str2);
                i = j6c.Vj;
            } else if (i3 == 5) {
                M0 = on6.M0(2131748443, str2);
                i = j6c.Wj;
            } else if (i3 == 7) {
                M0 = on6.M0(2131748442, str2);
                i = j6c.Xj;
            } else {
                M0 = on6.M0(2131748448, str2);
                i = j6c.Yj;
            }
            String str3 = M0;
            int i4 = i;
            x81 x81Var = (x81) w81Var.d.get(i3);
            Activity activity = parentActivity;
            if (x81Var != null) {
                j = x81Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            fe5[] fe5VarArr = this.V1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(cm.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                fe5VarArr[i3] = obj;
                fe5 fe5Var = this.V1[i3];
                fe5Var.d = j;
                fe5Var.a = i4;
                parentActivity = activity;
                gk2 gk2Var2 = new gk2(parentActivity, 4, 21, false, null);
                gk2Var2.setTag(Integer.valueOf(i3));
                gk2Var2.setBackgroundDrawable(j6c.K0(false));
                this.X1.addView(gk2Var2, zdf.o(-1, 50));
                gk2Var2.e(str3, cm.j0(j, false, false), true, true, false);
                if (gk2Var2.getTextView() != null) {
                    m7c.X(gk2Var2.getTextView(), j6c.d5, null);
                } else {
                    gk2Var2.setTextColor(j6c.v0(null, j6c.d5, false));
                }
                int i6 = j6c.e7;
                ck2 ck2Var = gk2Var2.r;
                if (ck2Var != null) {
                    ck2Var.b(i4, i4, i6);
                }
                gk2Var2.setOnClickListener(new tj3(this, g91Var, (byte) 1));
                this.W1[i3] = gk2Var2;
                gk2Var = gk2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                fe5VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (gk2Var != null) {
            gk2Var.setNeedDivider(false);
        }
        mk3 mk3Var2 = this.R1;
        fe5[] fe5VarArr2 = this.V1;
        mk3Var2.b = fe5VarArr2;
        mk3Var2.J = g91Var;
        mk3Var2.invalidate();
        mk3Var2.c = new float[fe5VarArr2.length];
        mk3Var2.d = new float[fe5VarArr2.length];
        mk3Var2.e = new float[fe5VarArr2.length];
        mk3Var2.c(false);
        if (mk3Var2.H > 1) {
            mk3Var2.f = 0.0f;
        } else {
            mk3Var2.f = 1.0f;
        }
        o81 o81Var = new o81(this, getContext(), c91Var);
        this.Y1 = o81Var;
        int M = cm.M(80.0f);
        if (o81Var.x == null) {
            o81Var.w = M;
            int i7 = 0;
            while (true) {
                p3d p3dVar = o81Var.n;
                if (i7 >= p3dVar.getViewPages().length) {
                    break;
                }
                bn9 a = o81Var.a(p3dVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Y1.setCacheModel(g91Var);
        this.Y1.setDelegate(new o97(this, g91Var));
        e01 e01Var = this.s1;
        if (e01Var != null) {
            e01Var.setChildLayout(this.Y1);
        } else {
            T0();
            this.X1.addView(this.U1, zdf.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        return new kz0(this, (byte) 1);
    }

    @Override
    public final CharSequence E0() {
        return this.q1.getMessagesController().c1(this.Z1);
    }

    @Override
    public final void K0(l4b l4bVar) {
        this.m1.l(new gs2(this, (byte) 5));
        if (this.s1 != null) {
            T0();
            l4bVar.addView(this.U1, zdf.e(-1, 72, 80));
        }
    }

    public final void T0() {
        r81 r81Var = new r81(getContext());
        this.U1 = r81Var;
        r81Var.a.setOnClickListener(new kk3(this, (byte) 0));
        mk3 mk3Var = this.R1;
        if (mk3Var != null) {
            this.U1.a(mk3Var.a(), true);
        }
    }
}

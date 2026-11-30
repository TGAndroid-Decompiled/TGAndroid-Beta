package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class mf3 extends oy0 {
    public final lf3 S1;
    public final u61 T1;
    public final uy6 U1;
    public p61 V1;
    public final g45[] W1;
    public final bh2[] X1;
    public final LinearLayout Y1;
    public final m61 Z1;
    public final long a2;
    public final e71 b2;

    public mf3(a71 a71Var, u61 u61Var, e71 e71Var, uy6 uy6Var) {
        super((e) a71Var, false, !e71Var.h(), (kqb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.W1 = new g45[8];
        this.X1 = new bh2[8];
        this.U1 = uy6Var;
        this.T1 = u61Var;
        this.b2 = e71Var;
        this.a2 = u61Var.a;
        this.r0 = false;
        X0();
        this.r0 = true;
        this.u1 = 0.2f;
        Activity parentActivity = a71Var.getParentActivity();
        J();
        this.w0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.Y1 = linearLayout;
        linearLayout.setOrientation(1);
        lf3 lf3Var = new lf3(getContext(), u61Var.a, uy6Var);
        this.S1 = lf3Var;
        linearLayout.addView(lf3Var, que.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        bh2 bh2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = sc6.M0(2131748509, str2);
                i = pqb.ck;
            } else if (i3 == r6) {
                M0 = sc6.M0(2131748505, str2);
                i = pqb.Yj;
            } else if (i3 == 2) {
                M0 = sc6.M0(2131748514, str2);
                i = pqb.Zj;
            } else if (i3 == 3) {
                M0 = sc6.M0(2131748511, str2);
                i = pqb.ak;
            } else if (i3 == 4) {
                M0 = sc6.M0(2131748521, str2);
                i = pqb.dk;
            } else if (i3 == 5) {
                M0 = sc6.M0(2131748507, str2);
                i = pqb.ek;
            } else if (i3 == 7) {
                M0 = sc6.M0(2131748506, str2);
                i = pqb.fk;
            } else {
                M0 = sc6.M0(2131748512, str2);
                i = pqb.gk;
            }
            String str3 = M0;
            int i4 = i;
            v61 v61Var = (v61) u61Var.d.get(i3);
            Activity activity = parentActivity;
            if (v61Var != null) {
                j = v61Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            g45[] g45VarArr = this.W1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(gl.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                g45VarArr[i3] = obj;
                g45 g45Var = this.W1[i3];
                g45Var.d = j;
                g45Var.a = i4;
                parentActivity = activity;
                bh2 bh2Var2 = new bh2(parentActivity, 4, 21, false, null);
                bh2Var2.setTag(Integer.valueOf(i3));
                bh2Var2.setBackgroundDrawable(pqb.L0(false));
                this.Y1.addView(bh2Var2, que.o(-1, 50));
                bh2Var2.e(str3, gl.j0(j, false, false), true, true, false);
                if (bh2Var2.getTextView() != null) {
                    nrb.X(bh2Var2.getTextView(), pqb.j5, null);
                } else {
                    bh2Var2.setTextColor(pqb.w0(null, pqb.j5, false));
                }
                int i6 = pqb.k7;
                xg2 xg2Var = bh2Var2.r;
                if (xg2Var != null) {
                    xg2Var.b(i4, i4, i6);
                }
                bh2Var2.setOnClickListener(new se3(this, e71Var, (byte) 1));
                this.X1[i3] = bh2Var2;
                bh2Var = bh2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                g45VarArr[i3] = str;
                this.X1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (bh2Var != null) {
            bh2Var.setNeedDivider(false);
        }
        lf3 lf3Var2 = this.S1;
        g45[] g45VarArr2 = this.W1;
        lf3Var2.b = g45VarArr2;
        lf3Var2.G = e71Var;
        lf3Var2.invalidate();
        lf3Var2.c = new float[g45VarArr2.length];
        lf3Var2.d = new float[g45VarArr2.length];
        lf3Var2.e = new float[g45VarArr2.length];
        lf3Var2.c(false);
        if (lf3Var2.E > 1) {
            lf3Var2.f = 0.0f;
        } else {
            lf3Var2.f = 1.0f;
        }
        m61 m61Var = new m61(this, getContext(), a71Var);
        this.Z1 = m61Var;
        int M = gl.M(80.0f);
        if (m61Var.x == null) {
            m61Var.w = M;
            int i7 = 0;
            while (true) {
                mlc mlcVar = m61Var.n;
                if (i7 >= mlcVar.getViewPages().length) {
                    break;
                }
                l99 a = m61Var.a(mlcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Z1.setCacheModel(e71Var);
        this.Z1.setDelegate(new th2(this, e71Var, false, (byte) 23));
        iy0 iy0Var = this.t1;
        if (iy0Var != null) {
            iy0Var.setChildLayout(this.Z1);
        } else {
            Z0();
            this.Y1.addView(this.V1, que.r(-1, 72, 80));
        }
        if (this.V1 != null) {
            this.V1.a(this.S1.a(), true);
        }
    }

    @Override
    public final k99 H0(l99 l99Var) {
        return new ox0(this, (byte) 1);
    }

    @Override
    public final CharSequence K0() {
        return this.r1.getMessagesController().c1(this.a2);
    }

    @Override
    public final void Q0(jpa jpaVar) {
        this.n1.j(new cp2(this, (byte) 4));
        if (this.t1 != null) {
            Z0();
            jpaVar.addView(this.V1, que.e(-1, 72, 80));
        }
    }

    public final void Z0() {
        p61 p61Var = new p61(getContext());
        this.V1 = p61Var;
        p61Var.a.setOnClickListener(new t81(this, (byte) 29));
        lf3 lf3Var = this.S1;
        if (lf3Var != null) {
            this.V1.a(lf3Var.a(), true);
        }
    }
}

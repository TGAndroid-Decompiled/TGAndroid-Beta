package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class pf3 extends oy0 {
    public final of3 S1;
    public final u61 T1;
    public final vz6 U1;
    public p61 V1;
    public final k55[] W1;
    public final ch2[] X1;
    public final LinearLayout Y1;
    public final m61 Z1;
    public final long a2;
    public final e71 b2;

    public pf3(a71 a71Var, u61 u61Var, e71 e71Var, vz6 vz6Var) {
        super((e) a71Var, false, !e71Var.h(), (trb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.W1 = new k55[8];
        this.X1 = new ch2[8];
        this.U1 = vz6Var;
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
        of3 of3Var = new of3(getContext(), u61Var.a, vz6Var);
        this.S1 = of3Var;
        linearLayout.addView(of3Var, rwe.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ch2 ch2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = xd6.M0(2131748509, str2);
                i = xrb.ck;
            } else if (i3 == r6) {
                M0 = xd6.M0(2131748505, str2);
                i = xrb.Yj;
            } else if (i3 == 2) {
                M0 = xd6.M0(2131748514, str2);
                i = xrb.Zj;
            } else if (i3 == 3) {
                M0 = xd6.M0(2131748511, str2);
                i = xrb.ak;
            } else if (i3 == 4) {
                M0 = xd6.M0(2131748521, str2);
                i = xrb.dk;
            } else if (i3 == 5) {
                M0 = xd6.M0(2131748507, str2);
                i = xrb.ek;
            } else if (i3 == 7) {
                M0 = xd6.M0(2131748506, str2);
                i = xrb.fk;
            } else {
                M0 = xd6.M0(2131748512, str2);
                i = xrb.gk;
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
            k55[] k55VarArr = this.W1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(hl.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                k55VarArr[i3] = obj;
                k55 k55Var = this.W1[i3];
                k55Var.d = j;
                k55Var.a = i4;
                parentActivity = activity;
                ch2 ch2Var2 = new ch2(parentActivity, 4, 21, false, null);
                ch2Var2.setTag(Integer.valueOf(i3));
                ch2Var2.setBackgroundDrawable(xrb.L0(false));
                this.Y1.addView(ch2Var2, rwe.o(-1, 50));
                ch2Var2.e(str3, hl.j0(j, false, false), true, true, false);
                if (ch2Var2.getTextView() != null) {
                    vsb.X(ch2Var2.getTextView(), xrb.j5, null);
                } else {
                    ch2Var2.setTextColor(xrb.w0(null, xrb.j5, false));
                }
                int i6 = xrb.k7;
                yg2 yg2Var = ch2Var2.r;
                if (yg2Var != null) {
                    yg2Var.b(i4, i4, i6);
                }
                ch2Var2.setOnClickListener(new ve3(this, e71Var, (byte) 1));
                this.X1[i3] = ch2Var2;
                ch2Var = ch2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                k55VarArr[i3] = str;
                this.X1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ch2Var != null) {
            ch2Var.setNeedDivider(false);
        }
        of3 of3Var2 = this.S1;
        k55[] k55VarArr2 = this.W1;
        of3Var2.b = k55VarArr2;
        of3Var2.G = e71Var;
        of3Var2.invalidate();
        of3Var2.c = new float[k55VarArr2.length];
        of3Var2.d = new float[k55VarArr2.length];
        of3Var2.e = new float[k55VarArr2.length];
        of3Var2.c(false);
        if (of3Var2.E > 1) {
            of3Var2.f = 0.0f;
        } else {
            of3Var2.f = 1.0f;
        }
        m61 m61Var = new m61(this, getContext(), a71Var);
        this.Z1 = m61Var;
        int M = hl.M(80.0f);
        if (m61Var.x == null) {
            m61Var.w = M;
            int i7 = 0;
            while (true) {
                umc umcVar = m61Var.n;
                if (i7 >= umcVar.getViewPages().length) {
                    break;
                }
                ra9 a = m61Var.a(umcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Z1.setCacheModel(e71Var);
        this.Z1.setDelegate(new uh2(this, e71Var, false, (byte) 23));
        iy0 iy0Var = this.t1;
        if (iy0Var != null) {
            iy0Var.setChildLayout(this.Z1);
        } else {
            Z0();
            this.Y1.addView(this.V1, rwe.r(-1, 72, 80));
        }
        if (this.V1 != null) {
            this.V1.a(this.S1.a(), true);
        }
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        return new ox0(this, (byte) 1);
    }

    @Override
    public final CharSequence K0() {
        return this.r1.getMessagesController().c1(this.a2);
    }

    @Override
    public final void Q0(rqa rqaVar) {
        this.n1.j(new dp2(this, (byte) 4));
        if (this.t1 != null) {
            Z0();
            rqaVar.addView(this.V1, rwe.e(-1, 72, 80));
        }
    }

    public final void Z0() {
        p61 p61Var = new p61(getContext());
        this.V1 = p61Var;
        p61Var.a.setOnClickListener(new t81(this, (byte) 29));
        of3 of3Var = this.S1;
        if (of3Var != null) {
            this.V1.a(of3Var.a(), true);
        }
    }
}

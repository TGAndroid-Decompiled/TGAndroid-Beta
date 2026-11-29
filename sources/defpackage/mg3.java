package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class mg3 extends nz0 {
    public final lg3 S1;
    public final t71 T1;
    public final si2 U1;
    public o71 V1;
    public final c55[] W1;
    public final ai2[] X1;
    public final LinearLayout Y1;
    public final l71 Z1;
    public final long a2;
    public final d81 b2;

    public mg3(z71 z71Var, t71 t71Var, d81 d81Var, si2 si2Var) {
        super((e) z71Var, false, !d81Var.h(), (wqb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.W1 = new c55[8];
        this.X1 = new ai2[8];
        this.U1 = si2Var;
        this.T1 = t71Var;
        this.b2 = d81Var;
        this.a2 = t71Var.a;
        this.r0 = false;
        X0();
        this.r0 = true;
        this.u1 = 0.2f;
        Activity parentActivity = z71Var.getParentActivity();
        J();
        this.w0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.Y1 = linearLayout;
        linearLayout.setOrientation(1);
        lg3 lg3Var = new lg3(getContext(), t71Var.a, si2Var);
        this.S1 = lg3Var;
        linearLayout.addView(lg3Var, dve.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ai2 ai2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = nd6.M0(2131748485, str2);
                i = brb.ck;
            } else if (i3 == r6) {
                M0 = nd6.M0(2131748481, str2);
                i = brb.Yj;
            } else if (i3 == 2) {
                M0 = nd6.M0(2131748490, str2);
                i = brb.Zj;
            } else if (i3 == 3) {
                M0 = nd6.M0(2131748487, str2);
                i = brb.ak;
            } else if (i3 == 4) {
                M0 = nd6.M0(2131748497, str2);
                i = brb.dk;
            } else if (i3 == 5) {
                M0 = nd6.M0(2131748483, str2);
                i = brb.ek;
            } else if (i3 == 7) {
                M0 = nd6.M0(2131748482, str2);
                i = brb.fk;
            } else {
                M0 = nd6.M0(2131748488, str2);
                i = brb.gk;
            }
            String str3 = M0;
            int i4 = i;
            u71 u71Var = (u71) t71Var.d.get(i3);
            Activity activity = parentActivity;
            if (u71Var != null) {
                j = u71Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            c55[] c55VarArr = this.W1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(hm.L(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                c55VarArr[i3] = obj;
                c55 c55Var = this.W1[i3];
                c55Var.d = j;
                c55Var.a = i4;
                parentActivity = activity;
                ai2 ai2Var2 = new ai2(parentActivity, 4, 21, false, null);
                ai2Var2.setTag(Integer.valueOf(i3));
                ai2Var2.setBackgroundDrawable(brb.L0(false));
                this.Y1.addView(ai2Var2, dve.o(-1, 50));
                ai2Var2.e(str3, hm.i0(j, false, false), true, true, false);
                if (ai2Var2.getTextView() != null) {
                    asb.X(ai2Var2.getTextView(), brb.j5, null);
                } else {
                    ai2Var2.setTextColor(brb.w0(null, brb.j5, false));
                }
                int i6 = brb.k7;
                vh2 vh2Var = ai2Var2.r;
                if (vh2Var != null) {
                    vh2Var.b(i4, i4, i6);
                }
                ai2Var2.setOnClickListener(new sf3(this, d81Var, (byte) 1));
                this.X1[i3] = ai2Var2;
                ai2Var = ai2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                c55VarArr[i3] = str;
                this.X1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ai2Var != null) {
            ai2Var.setNeedDivider(false);
        }
        lg3 lg3Var2 = this.S1;
        c55[] c55VarArr2 = this.W1;
        lg3Var2.b = c55VarArr2;
        lg3Var2.G = d81Var;
        lg3Var2.invalidate();
        lg3Var2.c = new float[c55VarArr2.length];
        lg3Var2.d = new float[c55VarArr2.length];
        lg3Var2.e = new float[c55VarArr2.length];
        lg3Var2.c(false);
        if (lg3Var2.E > 1) {
            lg3Var2.f = 0.0f;
        } else {
            lg3Var2.f = 1.0f;
        }
        l71 l71Var = new l71(this, getContext(), z71Var);
        this.Z1 = l71Var;
        int L = hm.L(80.0f);
        if (l71Var.x == null) {
            l71Var.w = L;
            int i7 = 0;
            while (true) {
                xlc xlcVar = l71Var.n;
                if (i7 >= xlcVar.getViewPages().length) {
                    break;
                }
                u99 a = l71Var.a(xlcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), L);
                }
                i7++;
            }
        }
        this.Z1.setCacheModel(d81Var);
        this.Z1.setDelegate(new nz6(this, d81Var, false, (byte) 22));
        hz0 hz0Var = this.t1;
        if (hz0Var != null) {
            hz0Var.setChildLayout(this.Z1);
        } else {
            Z0();
            this.Y1.addView(this.V1, dve.r(-1, 72, 80));
        }
        if (this.V1 != null) {
            this.V1.a(this.S1.a(), true);
        }
    }

    @Override
    public final t99 H0(u99 u99Var) {
        return new ny0(this, (byte) 1);
    }

    @Override
    public final CharSequence K0() {
        return this.r1.getMessagesController().d1(this.a2);
    }

    @Override
    public final void Q0(rpa rpaVar) {
        this.n1.j(new wp2(this, (byte) 5));
        if (this.t1 != null) {
            Z0();
            rpaVar.addView(this.V1, dve.e(-1, 72, 80));
        }
    }

    public final void Z0() {
        o71 o71Var = new o71(getContext());
        this.V1 = o71Var;
        o71Var.a.setOnClickListener(new jg3(this, (byte) 0));
        lg3 lg3Var = this.S1;
        if (lg3Var != null) {
            this.V1.a(lg3Var.a(), true);
        }
    }
}

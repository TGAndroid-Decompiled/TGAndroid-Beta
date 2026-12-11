package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class mh3 extends wz0 {
    public final lh3 O1;
    public final c81 P1;
    public final w27 Q1;
    public x71 R1;
    public final v85[] S1;
    public final ri2[] T1;
    public final LinearLayout U1;
    public final u71 V1;
    public final long W1;
    public final m81 X1;

    public mh3(i81 i81Var, c81 c81Var, m81 m81Var, w27 w27Var) {
        super((e) i81Var, false, !m81Var.h(), (ewb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new v85[8];
        this.T1 = new ri2[8];
        this.Q1 = w27Var;
        this.P1 = c81Var;
        this.X1 = m81Var;
        this.W1 = c81Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = i81Var.getParentActivity();
        F();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        lh3 lh3Var = new lh3(getContext(), c81Var.a, w27Var);
        this.O1 = lh3Var;
        linearLayout.addView(lh3Var, b1f.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ri2 ri2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = jh6.M0(2131748490, str2);
                i = jwb.ak;
            } else if (i3 == r6) {
                M0 = jh6.M0(2131748486, str2);
                i = jwb.Wj;
            } else if (i3 == 2) {
                M0 = jh6.M0(2131748495, str2);
                i = jwb.Xj;
            } else if (i3 == 3) {
                M0 = jh6.M0(2131748492, str2);
                i = jwb.Yj;
            } else if (i3 == 4) {
                M0 = jh6.M0(2131748502, str2);
                i = jwb.bk;
            } else if (i3 == 5) {
                M0 = jh6.M0(2131748488, str2);
                i = jwb.ck;
            } else if (i3 == 7) {
                M0 = jh6.M0(2131748487, str2);
                i = jwb.dk;
            } else {
                M0 = jh6.M0(2131748493, str2);
                i = jwb.ek;
            }
            String str3 = M0;
            int i4 = i;
            d81 d81Var = (d81) c81Var.d.get(i3);
            Activity activity = parentActivity;
            if (d81Var != null) {
                j = d81Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            v85[] v85VarArr = this.S1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(am.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                v85VarArr[i3] = obj;
                v85 v85Var = this.S1[i3];
                v85Var.d = j;
                v85Var.a = i4;
                parentActivity = activity;
                ri2 ri2Var2 = new ri2(parentActivity, 4, 21, false, null);
                ri2Var2.setTag(Integer.valueOf(i3));
                ri2Var2.setBackgroundDrawable(jwb.M0(false));
                this.U1.addView(ri2Var2, b1f.o(-1, 50));
                ri2Var2.e(str3, am.j0(j, false, false), true, true, false);
                if (ri2Var2.getTextView() != null) {
                    hxb.X(ri2Var2.getTextView(), jwb.j5, null);
                } else {
                    ri2Var2.setTextColor(jwb.x0(null, jwb.j5, false));
                }
                int i6 = jwb.k7;
                mi2 mi2Var = ri2Var2.r;
                if (mi2Var != null) {
                    mi2Var.b(i4, i4, i6);
                }
                ri2Var2.setOnClickListener(new sg3(this, m81Var, (byte) 1));
                this.T1[i3] = ri2Var2;
                ri2Var = ri2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                v85VarArr[i3] = str;
                this.T1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ri2Var != null) {
            ri2Var.setNeedDivider(false);
        }
        lh3 lh3Var2 = this.O1;
        v85[] v85VarArr2 = this.S1;
        lh3Var2.b = v85VarArr2;
        lh3Var2.G = m81Var;
        lh3Var2.invalidate();
        lh3Var2.c = new float[v85VarArr2.length];
        lh3Var2.d = new float[v85VarArr2.length];
        lh3Var2.e = new float[v85VarArr2.length];
        lh3Var2.c(false);
        if (lh3Var2.E > 1) {
            lh3Var2.f = 0.0f;
        } else {
            lh3Var2.f = 1.0f;
        }
        u71 u71Var = new u71(this, getContext(), i81Var);
        this.V1 = u71Var;
        int M = am.M(80.0f);
        if (u71Var.x == null) {
            u71Var.w = M;
            int i7 = 0;
            while (true) {
                crc crcVar = u71Var.n;
                if (i7 >= crcVar.getViewPages().length) {
                    break;
                }
                ye9 a = u71Var.a(crcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.V1.setCacheModel(m81Var);
        this.V1.setDelegate(new w27(this, m81Var, (byte) 21));
        qz0 qz0Var = this.p1;
        if (qz0Var != null) {
            qz0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, b1f.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        return new wy0(this, (byte) 1);
    }

    @Override
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override
    public final void K0(bva bvaVar) {
        this.j1.j(new pq2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            bvaVar.addView(this.R1, b1f.e(-1, 72, 80));
        }
    }

    public final void T0() {
        x71 x71Var = new x71(getContext());
        this.R1 = x71Var;
        x71Var.a.setOnClickListener(new jh3(this, (byte) 0));
        lh3 lh3Var = this.O1;
        if (lh3Var != null) {
            this.R1.a(lh3Var.a(), true);
        }
    }
}

package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class nh3 extends wz0 {
    public final mh3 O1;
    public final c81 P1;
    public final i37 Q1;
    public x71 R1;
    public final w85[] S1;
    public final ri2[] T1;
    public final LinearLayout U1;
    public final u71 V1;
    public final long W1;
    public final m81 X1;

    public nh3(i81 i81Var, c81 c81Var, m81 m81Var, i37 i37Var) {
        super((e) i81Var, false, !m81Var.h(), (iwb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new w85[8];
        this.T1 = new ri2[8];
        this.Q1 = i37Var;
        this.P1 = c81Var;
        this.X1 = m81Var;
        this.W1 = c81Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = i81Var.getParentActivity();
        G();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        mh3 mh3Var = new mh3(getContext(), c81Var.a, i37Var);
        this.O1 = mh3Var;
        linearLayout.addView(mh3Var, k1f.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ri2 ri2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = kh6.M0(2131748498, str2);
                i = nwb.ak;
            } else if (i3 == r6) {
                M0 = kh6.M0(2131748494, str2);
                i = nwb.Wj;
            } else if (i3 == 2) {
                M0 = kh6.M0(2131748503, str2);
                i = nwb.Xj;
            } else if (i3 == 3) {
                M0 = kh6.M0(2131748500, str2);
                i = nwb.Yj;
            } else if (i3 == 4) {
                M0 = kh6.M0(2131748510, str2);
                i = nwb.bk;
            } else if (i3 == 5) {
                M0 = kh6.M0(2131748496, str2);
                i = nwb.ck;
            } else if (i3 == 7) {
                M0 = kh6.M0(2131748495, str2);
                i = nwb.dk;
            } else {
                M0 = kh6.M0(2131748501, str2);
                i = nwb.ek;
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
            w85[] w85VarArr = this.S1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(bm.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                w85VarArr[i3] = obj;
                w85 w85Var = this.S1[i3];
                w85Var.d = j;
                w85Var.a = i4;
                parentActivity = activity;
                ri2 ri2Var2 = new ri2(parentActivity, 4, 21, false, null);
                ri2Var2.setTag(Integer.valueOf(i3));
                ri2Var2.setBackgroundDrawable(nwb.M0(false));
                this.U1.addView(ri2Var2, k1f.o(-1, 50));
                ri2Var2.e(str3, bm.j0(j, false, false), true, true, false);
                if (ri2Var2.getTextView() != null) {
                    lxb.X(ri2Var2.getTextView(), nwb.j5, null);
                } else {
                    ri2Var2.setTextColor(nwb.x0(null, nwb.j5, false));
                }
                int i6 = nwb.k7;
                mi2 mi2Var = ri2Var2.r;
                if (mi2Var != null) {
                    mi2Var.b(i4, i4, i6);
                }
                ri2Var2.setOnClickListener(new tg3(this, m81Var, (byte) 1));
                this.T1[i3] = ri2Var2;
                ri2Var = ri2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                w85VarArr[i3] = str;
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
        mh3 mh3Var2 = this.O1;
        w85[] w85VarArr2 = this.S1;
        mh3Var2.b = w85VarArr2;
        mh3Var2.G = m81Var;
        mh3Var2.invalidate();
        mh3Var2.c = new float[w85VarArr2.length];
        mh3Var2.d = new float[w85VarArr2.length];
        mh3Var2.e = new float[w85VarArr2.length];
        mh3Var2.c(false);
        if (mh3Var2.E > 1) {
            mh3Var2.f = 0.0f;
        } else {
            mh3Var2.f = 1.0f;
        }
        u71 u71Var = new u71(this, getContext(), i81Var);
        this.V1 = u71Var;
        int M = bm.M(80.0f);
        if (u71Var.x == null) {
            u71Var.w = M;
            int i7 = 0;
            while (true) {
                mrc mrcVar = u71Var.n;
                if (i7 >= mrcVar.getViewPages().length) {
                    break;
                }
                hf9 a = u71Var.a(mrcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.V1.setCacheModel(m81Var);
        this.V1.setDelegate(new i37(this, m81Var, (byte) 21));
        qz0 qz0Var = this.p1;
        if (qz0Var != null) {
            qz0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, k1f.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        return new wy0(this, (byte) 1);
    }

    @Override
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override
    public final void K0(hva hvaVar) {
        this.j1.j(new qq2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            hvaVar.addView(this.R1, k1f.e(-1, 72, 80));
        }
    }

    public final void T0() {
        x71 x71Var = new x71(getContext());
        this.R1 = x71Var;
        x71Var.a.setOnClickListener(new kh3(this, (byte) 0));
        mh3 mh3Var = this.O1;
        if (mh3Var != null) {
            this.R1.a(mh3Var.a(), true);
        }
    }
}

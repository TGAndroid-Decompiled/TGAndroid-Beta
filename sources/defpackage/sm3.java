package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class sm3 extends rhc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final rm3 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public boolean X;
    public boolean Y;
    public final SpannableStringBuilder Z;
    public int a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final nm3 i0;
    public boolean j0;
    public final fm3 k0;

    public sm3(ye9 ye9Var, Context context, int i, int i2, boolean z, ewb ewbVar) {
        super(ye9Var, context, i, 0, true, null, ewbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new nm3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new fm3(this, (byte) 1);
        this.w = new ia2(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new rm3(i, new nm3(this, (byte) 1));
        this.Z = am.G2(am.Q2(jh6.M0(2131754162, null), -1, 0, new pf0(this, ewbVar, context), null), true);
        O(false);
        rx6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        ye9 ye9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && ye9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= ye9Var.getChildCount()) {
                        break;
                    } else if (ye9Var.getChildAt(i) instanceof ao4) {
                        if (this.e0 && !this.c0 && !TextUtils.isEmpty(this.h0)) {
                            X(true);
                        }
                    } else {
                        i++;
                    }
                }
            }
        } else {
            if (!this.j0) {
                if (ye9Var != null) {
                    for (int i2 = 0; i2 < ye9Var.getChildCount(); i2++) {
                        if (!(ye9Var.getChildAt(i2) instanceof ao4)) {
                        }
                    }
                }
            }
            this.T.a();
            break;
        }
        this.j0 = false;
    }

    public final void X(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm3.X(boolean):void");
    }
}

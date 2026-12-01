package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class ql3 extends qec {
    public final int Q;
    public final int R;
    public final boolean S;
    public final pl3 T;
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
    public final ll3 i0;
    public boolean j0;
    public final dl3 k0;

    public ql3(ub9 ub9Var, Context context, int i, int i2, boolean z, atb atbVar) {
        super(ub9Var, context, i, 0, true, null, atbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new ll3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new dl3(this, (byte) 1);
        this.w = new o92(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new pl3(i, new ll3(this, (byte) 1));
        this.Z = gl.E2(gl.O2(ue6.M0(2131754162, null), -1, 0, new re0(this, atbVar, context), null), true);
        O(false);
        nv6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        ub9 ub9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && ub9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= ub9Var.getChildCount()) {
                        break;
                    } else if (ub9Var.getChildAt(i) instanceof rm4) {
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
                if (ub9Var != null) {
                    for (int i2 = 0; i2 < ub9Var.getChildCount(); i2++) {
                        if (!(ub9Var.getChildAt(i2) instanceof rm4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql3.X(boolean):void");
    }
}

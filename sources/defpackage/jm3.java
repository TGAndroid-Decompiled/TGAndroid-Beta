package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class jm3 extends ahc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final im3 T;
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
    public final em3 i0;
    public boolean j0;
    public final wl3 k0;

    public jm3(td9 td9Var, Context context, int i, int i2, boolean z, hvb hvbVar) {
        super(td9Var, context, i, 0, true, null, hvbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new em3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new wl3(this, (byte) 1);
        this.w = new ba2(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new im3(i, new em3(this, (byte) 1));
        this.Z = pl.F2(pl.P2(ag6.M0(2131754162, null), -1, 0, new ff0(this, hvbVar, context), null), true);
        O(false);
        sw6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        td9 td9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && td9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= td9Var.getChildCount()) {
                        break;
                    } else if (td9Var.getChildAt(i) instanceof vn4) {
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
                if (td9Var != null) {
                    for (int i2 = 0; i2 < td9Var.getChildCount(); i2++) {
                        if (!(td9Var.getChildAt(i2) instanceof vn4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm3.X(boolean):void");
    }
}

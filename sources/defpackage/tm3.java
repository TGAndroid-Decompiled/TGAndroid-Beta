package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class tm3 extends bic {
    public final int Q;
    public final int R;
    public final boolean S;
    public final sm3 T;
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
    public final om3 i0;
    public boolean j0;
    public final gm3 k0;

    public tm3(hf9 hf9Var, Context context, int i, int i2, boolean z, iwb iwbVar) {
        super(hf9Var, context, i, 0, true, null, iwbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new om3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new gm3(this, (byte) 1);
        this.w = new ka2(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new sm3(i, new om3(this, (byte) 1));
        this.Z = bm.G2(bm.Q2(kh6.M0(2131754162, null), -1, 0, new pf0(this, iwbVar, context), null), true);
        O(false);
        dy6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        hf9 hf9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && hf9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= hf9Var.getChildCount()) {
                        break;
                    } else if (hf9Var.getChildAt(i) instanceof bo4) {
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
                if (hf9Var != null) {
                    for (int i2 = 0; i2 < hf9Var.getChildCount(); i2++) {
                        if (!(hf9Var.getChildAt(i2) instanceof bo4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm3.X(boolean):void");
    }
}

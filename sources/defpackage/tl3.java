package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class tl3 extends ncc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final sl3 T;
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
    public final ol3 i0;
    public boolean j0;
    public final gl3 k0;

    public tl3(u99 u99Var, Context context, int i, int i2, boolean z, wqb wqbVar) {
        super(u99Var, context, i, 0, true, null, wqbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new ol3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new gl3(this, (byte) 1);
        this.w = new q92(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new sl3(i, new ol3(this, (byte) 1));
        this.Z = hm.D2(hm.N2(nd6.M0(2131754138, null), -1, 0, new hf0(this, wqbVar, context), null), true);
        O(false);
        iu6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        u99 u99Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && u99Var != null) {
                int i = 0;
                while (true) {
                    if (i >= u99Var.getChildCount()) {
                        break;
                    } else if (u99Var.getChildAt(i) instanceof xl4) {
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
                if (u99Var != null) {
                    for (int i2 = 0; i2 < u99Var.getChildCount(); i2++) {
                        if (!(u99Var.getChildAt(i2) instanceof xl4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl3.X(boolean):void");
    }
}

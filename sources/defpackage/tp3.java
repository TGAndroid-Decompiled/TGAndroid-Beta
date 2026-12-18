package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class tp3 extends ksc {
    public final int T;
    public final int U;
    public final boolean V;
    public final sp3 W;
    public final ArrayList X;
    public final ArrayList Y;
    public final ArrayList Z;
    public boolean a0;
    public boolean b0;
    public final SpannableStringBuilder c0;
    public int d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public int i0;
    public int j0;
    public String k0;
    public final op3 l0;
    public boolean m0;
    public final gp3 n0;

    public tp3(bn9 bn9Var, Context context, int i, int i2, boolean z, f6c f6cVar) {
        super(bn9Var, context, i, 0, true, null, f6cVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new op3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new gp3(this, (byte) 1);
        this.w = new ob2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new sp3(i, new op3(this, (byte) 1));
        this.c0 = cm.G2(cm.Q2(on6.M0(2131754162, null), -1, 0, new bg0(this, f6cVar, context), null), true);
        O(false);
        l47.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        bn9 bn9Var = this.d;
        if (!isEmpty) {
            if (this.h0 && !this.f0 && bn9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= bn9Var.getChildCount()) {
                        break;
                    } else if (bn9Var.getChildAt(i) instanceof js4) {
                        if (this.h0 && !this.f0 && !TextUtils.isEmpty(this.k0)) {
                            X(true);
                        }
                    } else {
                        i++;
                    }
                }
            }
        } else {
            if (!this.m0) {
                if (bn9Var != null) {
                    for (int i2 = 0; i2 < bn9Var.getChildCount(); i2++) {
                        if (!(bn9Var.getChildAt(i2) instanceof js4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        this.m0 = false;
    }

    public final void X(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp3.X(boolean):void");
    }
}

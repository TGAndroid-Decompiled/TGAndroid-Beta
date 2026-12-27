package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class rq3 extends wde {
    public final int T;
    public final int U;
    public final boolean V;
    public final qq3 W;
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
    public final nq3 l0;
    public boolean m0;
    public final eq3 n0;

    public rq3(oo9 oo9Var, Context context, int i, int i2, boolean z, krd krdVar) {
        super(oo9Var, context, i, 0, true, null, krdVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new nq3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new eq3(this, (byte) 1);
        this.w = new hc2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new qq3(i, new nq3(this, (byte) 1));
        this.c0 = an.I2(an.S2(qo6.M0(2131754130, null), -1, 0, new zg0(this, krdVar, context), null), true);
        O(false);
        q57.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        oo9 oo9Var = this.d;
        if (!isEmpty) {
            if (this.h0 && !this.f0 && oo9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= oo9Var.getChildCount()) {
                        break;
                    } else if (oo9Var.getChildAt(i) instanceof it4) {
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
                if (oo9Var != null) {
                    for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
                        if (!(oo9Var.getChildAt(i2) instanceof it4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq3.X(boolean):void");
    }
}

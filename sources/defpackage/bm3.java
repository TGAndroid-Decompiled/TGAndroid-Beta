package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class bm3 extends kgf {
    public final int T;
    public final int U;
    public final boolean V;
    public final am3 W;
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
    public final xl3 l0;
    public boolean m0;
    public final ol3 n0;

    public bm3(rb9 rb9Var, Context context, int i, int i2, boolean z, wue wueVar) {
        super(rb9Var, context, i, 0, true, null, wueVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new xl3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new ol3(this, (byte) 1);
        this.w = new z82(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new am3(i, new xl3(this, (byte) 1));
        this.c0 = pm.I2(pm.S2(rf6.M0(2131754130, null), -1, 0, new ag0(this, wueVar, context), null), true);
        O(false);
        cw6.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        rb9 rb9Var = this.d;
        if (!isEmpty) {
            if (this.h0 && !this.f0 && rb9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= rb9Var.getChildCount()) {
                        break;
                    } else if (rb9Var.getChildAt(i) instanceof zm4) {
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
                if (rb9Var != null) {
                    for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
                        if (!(rb9Var.getChildAt(i2) instanceof zm4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm3.X(boolean):void");
    }
}

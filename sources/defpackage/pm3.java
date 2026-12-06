package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class pm3 extends hhc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final om3 T;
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
    public final km3 i0;
    public boolean j0;
    public final cm3 k0;

    public pm3(ce9 ce9Var, Context context, int i, int i2, boolean z, nvb nvbVar) {
        super(ce9Var, context, i, 0, true, null, nvbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new km3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new cm3(this, (byte) 1);
        this.w = new ga2(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new om3(i, new km3(this, (byte) 1));
        this.Z = ul.F2(ul.P2(fg6.M0(2131754162, null), -1, 0, new kf0(this, nvbVar, context), null), true);
        O(false);
        yw6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        ce9 ce9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && ce9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= ce9Var.getChildCount()) {
                        break;
                    } else if (ce9Var.getChildAt(i) instanceof wn4) {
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
                if (ce9Var != null) {
                    for (int i2 = 0; i2 < ce9Var.getChildCount(); i2++) {
                        if (!(ce9Var.getChildAt(i2) instanceof wn4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm3.X(boolean):void");
    }
}

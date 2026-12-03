package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class km3 extends lfc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final jm3 T;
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
    public final fm3 i0;
    public boolean j0;
    public final xl3 k0;

    public km3(mc9 mc9Var, Context context, int i, int i2, boolean z, stb stbVar) {
        super(mc9Var, context, i, 0, true, null, stbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new fm3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new xl3(this, (byte) 1);
        this.w = new ca2(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new jm3(i, new fm3(this, (byte) 1));
        this.Z = pl.F2(pl.P2(qf6.M0(2131754162, null), -1, 0, new ff0(this, stbVar, context), null), true);
        O(false);
        iw6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        mc9 mc9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && mc9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= mc9Var.getChildCount()) {
                        break;
                    } else if (mc9Var.getChildAt(i) instanceof mn4) {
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
                if (mc9Var != null) {
                    for (int i2 = 0; i2 < mc9Var.getChildCount(); i2++) {
                        if (!(mc9Var.getChildAt(i2) instanceof mn4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km3.X(boolean):void");
    }
}

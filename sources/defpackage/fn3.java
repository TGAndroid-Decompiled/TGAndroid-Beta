package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class fn3 extends kjc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final en3 T;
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
    public final an3 i0;
    public boolean j0;
    public final sm3 k0;

    public fn3(ag9 ag9Var, Context context, int i, int i2, boolean z, rxb rxbVar) {
        super(ag9Var, context, i, 0, true, null, rxbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new an3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new sm3(this, (byte) 1);
        this.w = new la2(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new en3(i, new an3(this, (byte) 1));
        this.Z = bm.G2(bm.Q2(fi6.M0(2131754162, null), -1, 0, new qf0(this, rxbVar, context), null), true);
        O(false);
        my6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        ag9 ag9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && ag9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= ag9Var.getChildCount()) {
                        break;
                    } else if (ag9Var.getChildAt(i) instanceof oo4) {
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
                if (ag9Var != null) {
                    for (int i2 = 0; i2 < ag9Var.getChildCount(); i2++) {
                        if (!(ag9Var.getChildAt(i2) instanceof oo4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn3.X(boolean):void");
    }
}

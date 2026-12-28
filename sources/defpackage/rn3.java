package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class rn3 extends o4f {
    public final int T;
    public final int U;
    public final boolean V;
    public final qn3 W;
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
    public final nn3 l0;
    public boolean m0;
    public final en3 n0;

    public rn3(kf9 kf9Var, Context context, int i, int i2, boolean z, wie wieVar) {
        super(kf9Var, context, i, 0, true, null, wieVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new nn3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new en3(this, (byte) 1);
        this.w = new fa2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new qn3(i, new nn3(this, (byte) 1));
        this.c0 = nm.I2(nm.S2(ki6.M0(2131754130, null), -1, 0, new gg0(this, wieVar, context), null), true);
        O(false);
        sy6.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        kf9 kf9Var = this.d;
        if (!isEmpty) {
            if (this.h0 && !this.f0 && kf9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= kf9Var.getChildCount()) {
                        break;
                    } else if (kf9Var.getChildAt(i) instanceof kp4) {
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
                if (kf9Var != null) {
                    for (int i2 = 0; i2 < kf9Var.getChildCount(); i2++) {
                        if (!(kf9Var.getChildAt(i2) instanceof kp4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn3.X(boolean):void");
    }
}

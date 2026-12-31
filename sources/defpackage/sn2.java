package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class sn2 extends sz0 {
    public kgf R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    public sn2(android.content.Context r18, defpackage.iqb r19, long r20, defpackage.yjf r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn2.<init>(android.content.Context, iqb, long, yjf):void");
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, false, new z82(this, (byte) 7), this.K0);
        this.R1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.V1) {
            i = 2131751905;
        } else {
            i = 2131751900;
        }
        return rf6.M0(i, null);
    }

    public final void U0(yjf yjfVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.V1) {
            Context context = getContext();
            wue wueVar = this.K0;
            String M0 = rf6.M0(2131751893, null);
            if (this.U1) {
                i = 2131751896;
            } else {
                i = 2131751895;
            }
            sk.M(context, wueVar, M0, rf6.M0(i, null), rf6.M0(2131754479, null), new kd7(this, yjfVar, z, (byte) 16)).show();
            return;
        }
        yjfVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            rb9 rb9Var = this.m1;
            View b1 = rb9Var.b1(this.W1 + 1);
            if (b1 instanceof g79) {
                ((g79) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = rb9Var.b1(this.W1 + 2);
            if (b12 instanceof g79) {
                ((g79) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}

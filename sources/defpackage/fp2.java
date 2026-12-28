package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class fp2 extends d01 {
    public o4f R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    public fp2(android.content.Context r18, defpackage.tub r19, long r20, defpackage.d8f r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp2.<init>(android.content.Context, tub, long, d8f):void");
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, false, new fa2(this, (byte) 7), this.K0);
        this.R1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.V1) {
            i = 2131751905;
        } else {
            i = 2131751900;
        }
        return ki6.M0(i, null);
    }

    public final void U0(d8f d8fVar, boolean z, boolean z2) {
        int i;
        if (z2 && !z && !this.V1) {
            Context context = getContext();
            wie wieVar = this.K0;
            String M0 = ki6.M0(2131751893, null);
            if (this.U1) {
                i = 2131751896;
            } else {
                i = 2131751895;
            }
            qk.M(context, wieVar, M0, ki6.M0(i, null), ki6.M0(2131754479, null), new eg7(this, d8fVar, z, (byte) 16)).show();
            return;
        }
        d8fVar.a(Boolean.valueOf(z));
        dismiss();
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            kf9 kf9Var = this.m1;
            View b1 = kf9Var.b1(this.W1 + 1);
            if (b1 instanceof va9) {
                ((va9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = kf9Var.b1(this.W1 + 2);
            if (b12 instanceof va9) {
                ((va9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}

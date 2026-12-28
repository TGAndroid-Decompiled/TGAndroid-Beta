package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class iaa extends d01 implements uv7 {
    public final int R1;
    public final f5b S1;
    public final HashSet T1;
    public final hb4 U1;
    public final FrameLayout V1;
    public final v61 W1;
    public g16 X1;
    public final z65 Y1;
    public final z65 Z1;
    public o4f a2;
    public dx5 b2;
    public boolean c2;
    public int d2;

    public iaa(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.a81 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iaa.<init>(org.telegram.ui.ActionBar.e, long, int, a81):void");
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new xq8(this, (byte) 20), this.K0);
        this.a2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(nm.M(9.0f) + this.b2.a + this.v0, 0, nm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        dx5 dx5Var = this.b2;
        int i = dx5Var.a;
        int i2 = this.v0;
        int i3 = dx5Var.d;
        this.V1.setPadding(i + i2, 0, dx5Var.c + i2, i3);
    }

    @Override
    public final g0g V(g0g g0gVar) {
        this.b2 = nm.J0(g0gVar, false);
        U0();
        return g0g.b;
    }

    public final boolean V0() {
        kf9 kf9Var = this.m1;
        if (kf9Var != null && kf9Var.K) {
            for (int i = 0; i < kf9Var.getChildCount(); i++) {
                if (kf9Var.getChildAt(i) instanceof kp4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if (i == yv7.M3 && (o4fVar = this.a2) != null) {
            o4fVar.O(true);
            if (V0()) {
                this.S1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        yv7.f(this.a).n(this, yv7.M3);
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            z65 z65Var = this.Y1;
            if (z65Var != null) {
                z65Var.a(aje.u0(aje.X5, this.K0));
            }
            z65 z65Var2 = this.Z1;
            if (z65Var2 != null) {
                z65Var2.a(aje.u0(aje.U6, this.K0));
            }
            int u0 = aje.u0(aje.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}

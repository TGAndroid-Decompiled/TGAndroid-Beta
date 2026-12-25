package defpackage;

import android.content.Context;
public final class uv7 extends d81 {
    public final byte p0;
    public final j11 q0;

    public uv7(j11 j11Var, Context context, z6c z6cVar, byte b) {
        super(z6cVar, context, true);
        this.p0 = b;
        this.q0 = j11Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.p0;
        boolean z = true;
        j11 j11Var = this.q0;
        switch (b) {
            case 0:
                wv7 wv7Var = (wv7) j11Var;
                if (wv7Var.h2 != 0.0f) {
                    z = false;
                }
                wv7Var.h2 = f;
                if (z) {
                    wv7Var.i2 = new il2(wv7Var, (byte) 2);
                    wv7Var.V0(false);
                }
                return f;
            default:
                svc svcVar = (svc) j11Var;
                if (svcVar.m2 != 0.0f) {
                    z = false;
                }
                svcVar.m2 = f;
                if (z) {
                    svcVar.n2 = new il2(svcVar, (byte) 4);
                    svcVar.a1(false);
                }
                return f;
        }
    }
}

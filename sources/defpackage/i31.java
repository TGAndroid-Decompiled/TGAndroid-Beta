package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i31 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public i31(j31 j31Var, wb9 wb9Var, boolean z, int i, int i2) {
        this.e = j31Var;
        this.f = wb9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i31.run():void");
    }

    public i31(gw1 gw1Var, int i, int i2, boolean z, ib9 ib9Var) {
        this.e = gw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = ib9Var;
    }

    public i31(vea veaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = veaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public i31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}

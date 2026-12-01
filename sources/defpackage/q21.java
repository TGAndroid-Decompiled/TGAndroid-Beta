package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q21 implements Runnable {
    public final byte a = 3;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public q21(r21 r21Var, m99 m99Var, boolean z, int i, int i2) {
        this.e = r21Var;
        this.f = m99Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q21.run():void");
    }

    public q21(ov1 ov1Var, int i, int i2, boolean z, y89 y89Var) {
        this.e = ov1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = y89Var;
    }

    public q21(nca ncaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ncaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public q21(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}

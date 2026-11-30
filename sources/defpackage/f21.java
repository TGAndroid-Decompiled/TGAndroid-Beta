package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f21 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public f21(g21 g21Var, e79 e79Var, boolean z, int i, int i2) {
        this.e = g21Var;
        this.f = e79Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.run():void");
    }

    public f21(cv1 cv1Var, int i, int i2, boolean z, q69 q69Var) {
        this.e = cv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = q69Var;
    }

    public f21(eaa eaaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = eaaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public f21(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}

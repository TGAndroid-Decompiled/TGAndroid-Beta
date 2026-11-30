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

    public f21(g21 g21Var, k89 k89Var, boolean z, int i, int i2) {
        this.e = g21Var;
        this.f = k89Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.run():void");
    }

    public f21(cv1 cv1Var, int i, int i2, boolean z, w79 w79Var) {
        this.e = cv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = w79Var;
    }

    public f21(kba kbaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = kbaVar;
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

package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c31 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public c31(d31 d31Var, ea9 ea9Var, boolean z, int i, int i2) {
        this.e = d31Var;
        this.f = ea9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c31.run():void");
    }

    public c31(bw1 bw1Var, int i, int i2, boolean z, q99 q99Var) {
        this.e = bw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = q99Var;
    }

    public c31(cda cdaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = cdaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public c31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}

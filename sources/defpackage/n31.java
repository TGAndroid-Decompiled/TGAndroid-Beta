package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n31 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public n31(o31 o31Var, ud9 ud9Var, boolean z, int i, int i2) {
        this.e = o31Var;
        this.f = ud9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n31.run():void");
    }

    public n31(gw1 gw1Var, int i, int i2, boolean z, gd9 gd9Var) {
        this.e = gw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = gd9Var;
    }

    public n31(nga ngaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ngaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public n31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}

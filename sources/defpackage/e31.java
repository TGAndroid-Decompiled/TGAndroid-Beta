package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e31 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public e31(f31 f31Var, l79 l79Var, boolean z, int i, int i2) {
        this.e = f31Var;
        this.f = l79Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e31.run():void");
    }

    public e31(zv1 zv1Var, int i, int i2, boolean z, x69 x69Var) {
        this.e = zv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = x69Var;
    }

    public e31(jaa jaaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = jaaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public e31(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}

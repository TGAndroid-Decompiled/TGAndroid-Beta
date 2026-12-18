package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f41 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public f41(g41 g41Var, vk9 vk9Var, boolean z, int i, int i2) {
        this.e = g41Var;
        this.f = vk9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f41.run():void");
    }

    public f41(zw1 zw1Var, int i, int i2, boolean z, hk9 hk9Var) {
        this.e = zw1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = hk9Var;
    }

    public f41(noa noaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = noaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public f41(TLObject tLObject, int i, boolean z, int i2, String str) {
        this.e = tLObject;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = str;
    }
}

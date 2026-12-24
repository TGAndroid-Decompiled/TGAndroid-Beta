package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mf5 implements Runnable {
    public final byte a = 1;
    public final kyc b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public mf5(pf5 pf5Var, String str, ye5 ye5Var, long j, long j2, kyc kycVar) {
        this.e = pf5Var;
        this.f = str;
        this.h = ye5Var;
        this.c = j;
        this.d = j2;
        this.b = kycVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mf5.run():void");
    }

    public mf5(meb mebVar, kyc kycVar, TLRPC.TL_error tL_error, TLObject tLObject, long j, long j2) {
        this.e = mebVar;
        this.b = kycVar;
        this.f = tL_error;
        this.h = tLObject;
        this.c = j;
        this.d = j2;
    }
}

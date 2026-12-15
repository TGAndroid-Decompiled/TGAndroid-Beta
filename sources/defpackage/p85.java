package defpackage;

import org.telegram.ui.Wallet.c;
public final class p85 implements Runnable {
    public volatile boolean a;
    public Runnable b;
    public final String c;
    public final long d;
    public final String e;
    public final byte[] f;
    public final smc h;
    public final c n;

    public p85(c cVar, String str, long j, String str2, byte[] bArr, smc smcVar) {
        this.n = cVar;
        this.c = str;
        this.d = j;
        this.e = str2;
        this.f = bArr;
        this.h = smcVar;
    }

    @Override
    public final synchronized void run() {
        if (this.a) {
            return;
        }
        this.b = this.n.b.emulateSend(this.c, this.d, this.e, this.f, new xg2(this, this.h, (byte) 19));
    }
}

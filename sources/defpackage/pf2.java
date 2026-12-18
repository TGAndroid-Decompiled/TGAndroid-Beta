package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pf2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public pf2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf2.run():void");
    }

    public pf2(kh0 kh0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = kh0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public pf2(ep7 ep7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = ep7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public pf2(sr7 sr7Var, long j, int i, long j2, pnc pncVar) {
        this.a = (byte) 3;
        this.e = sr7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = pncVar;
    }

    public pf2(sr7 sr7Var, long j, int i, jpb jpbVar, long j2) {
        this.a = (byte) 5;
        this.e = sr7Var;
        this.b = j;
        this.d = i;
        this.f = jpbVar;
        this.c = j2;
    }
}

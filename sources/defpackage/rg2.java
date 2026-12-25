package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rg2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public rg2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg2.run():void");
    }

    public rg2(li0 li0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = li0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public rg2(cq7 cq7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = cq7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public rg2(qs7 qs7Var, long j, int i, long j2, moc mocVar) {
        this.a = (byte) 3;
        this.e = qs7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = mocVar;
    }

    public rg2(qs7 qs7Var, long j, int i, lqb lqbVar, long j2) {
        this.a = (byte) 5;
        this.e = qs7Var;
        this.b = j;
        this.d = i;
        this.f = lqbVar;
        this.c = j2;
    }
}

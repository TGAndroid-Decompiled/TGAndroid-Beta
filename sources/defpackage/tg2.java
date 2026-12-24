package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tg2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public tg2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg2.run():void");
    }

    public tg2(li0 li0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = li0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public tg2(pq7 pq7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = pq7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public tg2(et7 et7Var, long j, int i, long j2, vpc vpcVar) {
        this.a = (byte) 3;
        this.e = et7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = vpcVar;
    }

    public tg2(et7 et7Var, long j, int i, krb krbVar, long j2) {
        this.a = (byte) 5;
        this.e = et7Var;
        this.b = j;
        this.d = i;
        this.f = krbVar;
        this.c = j2;
    }
}

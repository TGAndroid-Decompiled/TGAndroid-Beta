package defpackage;

import org.telegram.tgnet.TLRPC;
public final class me2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public me2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me2.run():void");
    }

    public me2(zg0 zg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = zg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public me2(lj7 lj7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = lj7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public me2(zl7 zl7Var, long j, int i, long j2, vec vecVar) {
        this.a = (byte) 3;
        this.e = zl7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = vecVar;
    }

    public me2(zl7 zl7Var, long j, int i, mhb mhbVar, long j2) {
        this.a = (byte) 5;
        this.e = zl7Var;
        this.b = j;
        this.d = i;
        this.f = mhbVar;
        this.c = j2;
    }
}

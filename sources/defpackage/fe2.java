package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class fe2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public fe2(uz5 uz5Var, int i, long j, long j2, hw1 hw1Var, ewb ewbVar) {
        this.a = (byte) 0;
        this.e = uz5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = hw1Var;
        this.h = ewbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe2.run():void");
    }

    public fe2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public fe2(jf6 jf6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = jf6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public fe2(rx6 rx6Var, long j, long j2, TL_bots.BotInfo botInfo, oe7 oe7Var, int i) {
        this.a = (byte) 2;
        this.e = rx6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = oe7Var;
        this.b = i;
    }

    public fe2(li7 li7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = li7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public fe2(zk7 zk7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = zk7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public fe2(zk7 zk7Var, long j, String str, long j2, int i, qs7 qs7Var) {
        this.a = (byte) 4;
        this.e = zk7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = qs7Var;
    }
}

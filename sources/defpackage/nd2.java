package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class nd2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public nd2(bw5 bw5Var, int i, long j, long j2, zv1 zv1Var, wqb wqbVar) {
        this.a = (byte) 0;
        this.e = bw5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = zv1Var;
        this.h = wqbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd2.run():void");
    }

    public nd2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public nd2(ob6 ob6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = ob6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public nd2(iu6 iu6Var, long j, long j2, TL_bots.BotInfo botInfo, fb7 fb7Var, int i) {
        this.a = (byte) 2;
        this.e = iu6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = fb7Var;
        this.b = i;
    }

    public nd2(ye7 ye7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = ye7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public nd2(nh7 nh7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = nh7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public nd2(nh7 nh7Var, long j, String str, long j2, int i, rv7 rv7Var) {
        this.a = (byte) 4;
        this.e = nh7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = rv7Var;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class qc2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qc2(gv5 gv5Var, int i, long j, long j2, cv1 cv1Var, kqb kqbVar) {
        this.a = (byte) 0;
        this.e = gv5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = cv1Var;
        this.h = kqbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc2.run():void");
    }

    public qc2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public qc2(sa6 sa6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = sa6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public qc2(ot6 ot6Var, long j, long j2, TL_bots.BotInfo botInfo, ja7 ja7Var, int i) {
        this.a = (byte) 2;
        this.e = ot6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = ja7Var;
        this.b = i;
    }

    public qc2(ce7 ce7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = ce7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public qc2(rg7 rg7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = rg7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public qc2(rg7 rg7Var, long j, String str, long j2, int i, iv7 iv7Var) {
        this.a = (byte) 4;
        this.e = rg7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = iv7Var;
    }
}

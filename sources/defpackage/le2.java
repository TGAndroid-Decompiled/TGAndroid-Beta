package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class le2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public le2(v06 v06Var, int i, long j, long j2, gw1 gw1Var, cyb cybVar) {
        this.a = (byte) 0;
        this.e = v06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = gw1Var;
        this.h = cybVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le2.run():void");
    }

    public le2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public le2(kg6 kg6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = kg6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public le2(sy6 sy6Var, long j, long j2, TL_bots.BotInfo botInfo, rf7 rf7Var, int i) {
        this.a = (byte) 2;
        this.e = sy6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = rf7Var;
        this.b = i;
    }

    public le2(oj7 oj7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = oj7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public le2(cm7 cm7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = cm7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public le2(cm7 cm7Var, long j, String str, long j2, int i, tt7 tt7Var) {
        this.a = (byte) 4;
        this.e = cm7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = tt7Var;
    }
}

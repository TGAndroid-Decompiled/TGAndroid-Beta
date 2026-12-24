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

    public le2(g16 g16Var, int i, long j, long j2, zv1 zv1Var, k0c k0cVar) {
        this.a = (byte) 0;
        this.e = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = zv1Var;
        this.h = k0cVar;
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

    public le2(wg6 wg6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = wg6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public le2(uz6 uz6Var, long j, long j2, TL_bots.BotInfo botInfo, ug7 ug7Var, int i) {
        this.a = (byte) 2;
        this.e = uz6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = ug7Var;
        this.b = i;
    }

    public le2(pk7 pk7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = pk7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public le2(en7 en7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = en7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public le2(en7 en7Var, long j, String str, long j2, int i, wu7 wu7Var) {
        this.a = (byte) 4;
        this.e = en7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = wu7Var;
    }
}

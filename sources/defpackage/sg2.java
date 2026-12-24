package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class sg2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public sg2(g76 g76Var, int i, long j, long j2, yx1 yx1Var, h8c h8cVar) {
        this.a = (byte) 0;
        this.e = g76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = yx1Var;
        this.h = h8cVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg2.run():void");
    }

    public sg2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public sg2(xm6 xm6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = xm6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public sg2(x57 x57Var, long j, long j2, TL_bots.BotInfo botInfo, um7 um7Var, int i) {
        this.a = (byte) 2;
        this.e = x57Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = um7Var;
        this.b = i;
    }

    public sg2(pq7 pq7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = pq7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public sg2(et7 et7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = et7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public sg2(et7 et7Var, long j, String str, long j2, int i, g18 g18Var) {
        this.a = (byte) 4;
        this.e = et7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = g18Var;
    }
}

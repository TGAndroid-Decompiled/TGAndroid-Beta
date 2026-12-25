package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class qg2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qg2(d76 d76Var, int i, long j, long j2, wx1 wx1Var, z6c z6cVar) {
        this.a = (byte) 0;
        this.e = d76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = wx1Var;
        this.h = z6cVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg2.run():void");
    }

    public qg2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public qg2(um6 um6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = um6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public qg2(i57 i57Var, long j, long j2, TL_bots.BotInfo botInfo, fm7 fm7Var, int i) {
        this.a = (byte) 2;
        this.e = i57Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = fm7Var;
        this.b = i;
    }

    public qg2(cq7 cq7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = cq7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public qg2(qs7 qs7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = qs7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public qg2(qs7 qs7Var, long j, String str, long j2, int i, s08 s08Var) {
        this.a = (byte) 4;
        this.e = qs7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = s08Var;
    }
}

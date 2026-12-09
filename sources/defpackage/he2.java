package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class he2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public he2(wz5 wz5Var, int i, long j, long j2, kw1 kw1Var, iwb iwbVar) {
        this.a = (byte) 0;
        this.e = wz5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = kw1Var;
        this.h = iwbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he2.run():void");
    }

    public he2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public he2(kf6 kf6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = kf6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public he2(dy6 dy6Var, long j, long j2, TL_bots.BotInfo botInfo, af7 af7Var, int i) {
        this.a = (byte) 2;
        this.e = dy6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = af7Var;
        this.b = i;
    }

    public he2(xi7 xi7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = xi7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public he2(ml7 ml7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = ml7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public he2(ml7 ml7Var, long j, String str, long j2, int i, dt7 dt7Var) {
        this.a = (byte) 4;
        this.e = ml7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = dt7Var;
    }
}

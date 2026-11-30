package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class rc2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public rc2(jw5 jw5Var, int i, long j, long j2, cv1 cv1Var, trb trbVar) {
        this.a = (byte) 0;
        this.e = jw5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = cv1Var;
        this.h = trbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.run():void");
    }

    public rc2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public rc2(xb6 xb6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = xb6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public rc2(qu6 qu6Var, long j, long j2, TL_bots.BotInfo botInfo, lb7 lb7Var, int i) {
        this.a = (byte) 2;
        this.e = qu6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = lb7Var;
        this.b = i;
    }

    public rc2(ef7 ef7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = ef7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public rc2(uh7 uh7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = uh7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public rc2(uh7 uh7Var, long j, String str, long j2, int i, pw7 pw7Var) {
        this.a = (byte) 4;
        this.e = uh7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = pw7Var;
    }
}

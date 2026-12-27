package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class jg2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public jg2(y66 y66Var, int i, long j, long j2, rx1 rx1Var, krd krdVar) {
        this.a = (byte) 0;
        this.e = y66Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = rx1Var;
        this.h = krdVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.run():void");
    }

    public jg2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public jg2(qm6 qm6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = qm6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public jg2(q57 q57Var, long j, long j2, TL_bots.BotInfo botInfo, mm7 mm7Var, int i) {
        this.a = (byte) 2;
        this.e = q57Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = mm7Var;
        this.b = i;
    }

    public jg2(kq7 kq7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = kq7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public jg2(at7 at7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = at7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public jg2(at7 at7Var, long j, String str, long j2, int i, c18 c18Var) {
        this.a = (byte) 4;
        this.e = at7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = c18Var;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ce2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ce2(h16 h16Var, int i, long j, long j2, yv1 yv1Var, ule uleVar) {
        this.a = (byte) 0;
        this.e = h16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = yv1Var;
        this.h = uleVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce2.run():void");
    }

    public ce2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public ce2(og6 og6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = og6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public ce2(zz6 zz6Var, long j, long j2, wsb wsbVar, dg7 dg7Var, int i) {
        this.a = (byte) 2;
        this.e = zz6Var;
        this.c = j;
        this.d = j2;
        this.f = wsbVar;
        this.h = dg7Var;
        this.b = i;
    }

    public ce2(mk7 mk7Var, long j, long j2, g8c g8cVar, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = mk7Var;
        this.c = j;
        this.d = j2;
        this.f = g8cVar;
        this.b = i;
        this.h = iArr;
    }

    public ce2(cn7 cn7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = cn7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public ce2(cn7 cn7Var, long j, String str, long j2, int i, bv7 bv7Var) {
        this.a = (byte) 4;
        this.e = cn7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = bv7Var;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class be2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public be2(g16 g16Var, int i, long j, long j2, yv1 yv1Var, wie wieVar) {
        this.a = (byte) 0;
        this.e = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = yv1Var;
        this.h = wieVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be2.run():void");
    }

    public be2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public be2(kg6 kg6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = kg6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public be2(sy6 sy6Var, long j, long j2, oqb oqbVar, we7 we7Var, int i) {
        this.a = (byte) 2;
        this.e = sy6Var;
        this.c = j;
        this.d = j2;
        this.f = oqbVar;
        this.h = we7Var;
        this.b = i;
    }

    public be2(gj7 gj7Var, long j, long j2, p5c p5cVar, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = gj7Var;
        this.c = j;
        this.d = j2;
        this.f = p5cVar;
        this.b = i;
        this.h = iArr;
    }

    public be2(xl7 xl7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = xl7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public be2(xl7 xl7Var, long j, String str, long j2, int i, wt7 wt7Var) {
        this.a = (byte) 4;
        this.e = xl7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = wt7Var;
    }
}

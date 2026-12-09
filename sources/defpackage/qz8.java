package defpackage;
public final class qz8 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public qz8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        bm.f3(new wka((ozb) this.c, (mg2) this.d, this.b, uob.c(bm.p, 2131623998, bm.M(120.0f), bm.M(140.0f), -16777216, 1), (byte) 13));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz8.run():void");
    }

    public qz8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public qz8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

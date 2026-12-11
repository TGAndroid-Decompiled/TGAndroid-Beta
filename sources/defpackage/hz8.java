package defpackage;
public final class hz8 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public hz8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        am.f3(new cka((jzb) this.c, (lg2) this.d, this.b, qob.c(am.p, 2131623998, am.M(120.0f), am.M(140.0f), -16777216, 1), (byte) 14));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz8.run():void");
    }

    public hz8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public hz8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

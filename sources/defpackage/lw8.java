package defpackage;
public final class lw8 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public lw8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        pm.h3(new mga((vxe) this.c, (ve2) this.d, this.b, jjb.c(pm.p, 2131623998, pm.M(120.0f), pm.M(140.0f), -16777216, 1), (byte) 15));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw8.run():void");
    }

    public lw8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public lw8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

package defpackage;
public final class pf5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public pf5(int i, int[] iArr, hc6 hc6Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = hc6Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf5.a():void");
    }

    private final void b() {
        fz8 fz8Var = (fz8) this.c;
        rx1 rx1Var = ((co1) this.d).b;
        int i = rx1.Yd;
        int i2 = this.b;
        rx1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        fz8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf5.run():void");
    }

    public pf5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public pf5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

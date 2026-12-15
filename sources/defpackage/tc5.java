package defpackage;
public final class tc5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public tc5(int i, int[] iArr, pj5 pj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = pj5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc5.a():void");
    }

    private final void b() {
        ar8 ar8Var = (ar8) this.c;
        gw1 gw1Var = ((pm1) this.d).b;
        int i = gw1.Pd;
        int i2 = this.b;
        gw1Var.Qa(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ar8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc5.run():void");
    }

    public tc5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public tc5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

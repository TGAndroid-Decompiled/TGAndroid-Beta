package defpackage;
public final class da5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public da5(int i, int[] iArr, nk5 nk5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = nk5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da5.a():void");
    }

    private final void b() {
        fx8 fx8Var = (fx8) this.c;
        od9 od9Var = (od9) this.d;
        int b = od9Var.b();
        int i = this.b;
        if (b == i && fx8Var.e.V2 == i && od9Var.f == 2) {
            fx8Var.t(od9Var, i);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da5.run():void");
    }

    public da5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public da5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

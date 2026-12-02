package defpackage;
public final class ea5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ea5(int i, int[] iArr, ok5 ok5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = ok5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea5.a():void");
    }

    private final void b() {
        gx8 gx8Var = (gx8) this.c;
        pd9 pd9Var = (pd9) this.d;
        int b = pd9Var.b();
        int i = this.b;
        if (b == i && gx8Var.e.V2 == i && pd9Var.f == 2) {
            gx8Var.t(pd9Var, i);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea5.run():void");
    }

    public ea5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ea5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

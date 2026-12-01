package defpackage;
public final class j95 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public j95(int i, int[] iArr, tj5 tj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = tj5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j95.a():void");
    }

    private final void b() {
        pw8 pw8Var = (pw8) this.c;
        zc9 zc9Var = (zc9) this.d;
        int b = zc9Var.b();
        int i = this.b;
        if (b == i && pw8Var.e.V2 == i && zc9Var.f == 2) {
            pw8Var.t(zc9Var, i);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j95.run():void");
    }

    public j95(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public j95(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

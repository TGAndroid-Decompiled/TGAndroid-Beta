package defpackage;
public final class ta5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ta5(int i, int[] iArr, uh5 uh5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = uh5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta5.a():void");
    }

    private final void b() {
        vy8 vy8Var = (vy8) this.c;
        ef9 ef9Var = (ef9) this.d;
        int b = ef9Var.b();
        int i = this.b;
        if (b == i && vy8Var.f.V2 == i && ef9Var.f == 2) {
            vy8Var.t(ef9Var, i);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta5.run():void");
    }

    public ta5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ta5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

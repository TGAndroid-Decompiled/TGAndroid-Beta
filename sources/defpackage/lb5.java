package defpackage;
public final class lb5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public lb5(int i, int[] iArr, j66 j66Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = j66Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.a():void");
    }

    private final void b() {
        vq8 vq8Var = (vq8) this.c;
        yv1 yv1Var = ((rm1) this.d).b;
        int i = yv1.Yd;
        int i2 = this.b;
        yv1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        vq8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb5.run():void");
    }

    public lb5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public lb5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

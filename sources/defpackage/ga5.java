package defpackage;
public final class ga5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ga5(int i, int[] iArr, ek5 ek5Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = ek5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga5.a():void");
    }

    private final void b() {
        ws8 ws8Var = (ws8) this.c;
        zv1 zv1Var = ((lm1) this.d).b;
        int i = zv1.Sd;
        int i2 = this.b;
        zv1Var.Sa(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ws8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga5.run():void");
    }

    public ga5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ga5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

package defpackage;
public final class t85 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public t85(int i, int[] iArr, b36 b36Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = b36Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t85.a():void");
    }

    private final void b() {
        sn8 sn8Var = (sn8) this.c;
        wu1 wu1Var = ((zl1) this.d).b;
        int i = wu1.Yd;
        int i2 = this.b;
        wu1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        sn8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t85.run():void");
    }

    public t85(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public t85(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

package defpackage;
public final class tf5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public tf5(int i, int[] iArr, mc6 mc6Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = mc6Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf5.a():void");
    }

    private final void b() {
        ky8 ky8Var = (ky8) this.c;
        wx1 wx1Var = ((go1) this.d).b;
        int i = wx1.Xd;
        int i2 = this.b;
        wx1Var.bb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ky8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf5.run():void");
    }

    public tf5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public tf5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

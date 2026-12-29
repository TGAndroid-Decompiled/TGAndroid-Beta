package defpackage;
public final class nb5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public nb5(int i, int[] iArr, m66 m66Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = m66Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb5.a():void");
    }

    private final void b() {
        ns8 ns8Var = (ns8) this.c;
        yv1 yv1Var = ((sm1) this.d).b;
        int i = yv1.Yd;
        int i2 = this.b;
        yv1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        ns8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb5.run():void");
    }

    public nb5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public nb5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

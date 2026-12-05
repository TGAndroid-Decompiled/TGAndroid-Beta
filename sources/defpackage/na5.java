package defpackage;
public final class na5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public na5(int i, int[] iArr, oh5 oh5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = oh5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na5.a():void");
    }

    private final void b() {
        my8 my8Var = (my8) this.c;
        ue9 ue9Var = (ue9) this.d;
        int b = ue9Var.b();
        int i = this.b;
        if (b == i && my8Var.e.V2 == i && ue9Var.f == 2) {
            my8Var.t(ue9Var, i);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na5.run():void");
    }

    public na5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public na5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

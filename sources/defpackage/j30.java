package defpackage;
public final class j30 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public j30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        s01 s01Var = (s01) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (s01Var.g) {
            z = s01Var.h;
        }
        if (!z) {
            runnable.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j30.run():void");
    }
}

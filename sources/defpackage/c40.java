package defpackage;
public final class c40 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public c40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        k11 k11Var = (k11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (k11Var.g) {
            z = k11Var.h;
        }
        if (!z) {
            runnable.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c40.run():void");
    }
}

package defpackage;
public final class n40 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public n40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        f21 f21Var = (f21) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (f21Var.g) {
            z = f21Var.h;
        }
        if (!z) {
            runnable.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n40.run():void");
    }
}

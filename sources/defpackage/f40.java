package defpackage;
public final class f40 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public f40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        p11 p11Var = (p11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (p11Var.g) {
            z = p11Var.h;
        }
        if (!z) {
            runnable.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f40.run():void");
    }
}

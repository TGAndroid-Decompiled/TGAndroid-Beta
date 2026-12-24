package defpackage;
public final class d40 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public d40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        m11 m11Var = (m11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (m11Var.g) {
            z = m11Var.h;
        }
        if (!z) {
            runnable.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d40.run():void");
    }
}

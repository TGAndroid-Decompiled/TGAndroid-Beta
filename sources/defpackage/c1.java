package defpackage;
public final class c1 implements Runnable {
    public final byte a;
    public final Object b;

    public c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        int i;
        int i2;
        e1 e1Var = (e1) this.b;
        while (true) {
            synchronized (e1Var.a) {
                while (!e1Var.e) {
                    try {
                        e1Var.a.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                i = e1Var.f;
                i2 = e1Var.g + 1;
                e1Var.g = i2;
            }
            e1Var.b.obtainMessage(1, i2, i).sendToTarget();
            try {
                Thread.sleep(5000L);
                if (e1Var.e && e1Var.f == i && e1Var.h != i2 && !e1Var.i) {
                    e1Var.i = true;
                    try {
                        e1Var.d.run();
                    } catch (Throwable th) {
                        fd4.g(th, true);
                    }
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1.run():void");
    }
}

package defpackage;
public final class c1 implements Runnable {
    public final byte a;
    public final Object b;

    public c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        hy hyVar = (hy) this.b;
        synchronized (hyVar.a) {
            if (hyVar.m) {
                return;
            }
            long j = hyVar.l - 1;
            hyVar.l = j;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                return;
            }
            if (i < 0) {
                hyVar.c(new IllegalStateException());
            } else {
                hyVar.a();
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1.run():void");
    }
}

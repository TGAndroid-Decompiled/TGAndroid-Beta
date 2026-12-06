package defpackage;
public final class c1 implements Runnable {
    public final byte a;
    public final Object b;

    public c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        ny nyVar = (ny) this.b;
        synchronized (nyVar.a) {
            if (nyVar.m) {
                return;
            }
            long j = nyVar.l - 1;
            nyVar.l = j;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                return;
            }
            if (i < 0) {
                nyVar.c(new IllegalStateException());
            } else {
                nyVar.a();
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1.run():void");
    }
}

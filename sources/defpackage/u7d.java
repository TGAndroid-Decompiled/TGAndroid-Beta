package defpackage;
public final class u7d implements Runnable {
    public final byte a;
    public final x7d b;

    public u7d(x7d x7dVar, byte b) {
        this.a = b;
        this.b = x7dVar;
    }

    private final void a() {
        x7d x7dVar = this.b;
        x7dVar.g();
        synchronized (x7dVar.a) {
            if (x7dVar.u) {
                return;
            }
            bm.g3(new u7d(x7dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u7d.run():void");
    }
}

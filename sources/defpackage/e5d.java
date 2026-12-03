package defpackage;
public final class e5d implements Runnable {
    public final byte a;
    public final h5d b;

    public e5d(h5d h5dVar, byte b) {
        this.a = b;
        this.b = h5dVar;
    }

    private final void a() {
        h5d h5dVar = this.b;
        h5dVar.g();
        synchronized (h5dVar.a) {
            if (h5dVar.u) {
                return;
            }
            pl.f3(new e5d(h5dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e5d.run():void");
    }
}

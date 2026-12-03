package defpackage;
public final class d5d implements Runnable {
    public final byte a;
    public final g5d b;

    public d5d(g5d g5dVar, byte b) {
        this.a = b;
        this.b = g5dVar;
    }

    private final void a() {
        g5d g5dVar = this.b;
        g5dVar.g();
        synchronized (g5dVar.a) {
            if (g5dVar.u) {
                return;
            }
            ol.e3(new d5d(g5dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5d.run():void");
    }
}

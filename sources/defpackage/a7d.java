package defpackage;
public final class a7d implements Runnable {
    public final byte a;
    public final d7d b;

    public a7d(d7d d7dVar, byte b) {
        this.a = b;
        this.b = d7dVar;
    }

    private final void a() {
        d7d d7dVar = this.b;
        d7dVar.g();
        synchronized (d7dVar.a) {
            if (d7dVar.u) {
                return;
            }
            ul.f3(new a7d(d7dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a7d.run():void");
    }
}

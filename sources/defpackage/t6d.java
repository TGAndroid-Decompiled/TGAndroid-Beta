package defpackage;
public final class t6d implements Runnable {
    public final byte a;
    public final w6d b;

    public t6d(w6d w6dVar, byte b) {
        this.a = b;
        this.b = w6dVar;
    }

    private final void a() {
        w6d w6dVar = this.b;
        w6dVar.g();
        synchronized (w6dVar.a) {
            if (w6dVar.u) {
                return;
            }
            pl.f3(new t6d(w6dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6d.run():void");
    }
}

package defpackage;
public final class l7d implements Runnable {
    public final byte a;
    public final o7d b;

    public l7d(o7d o7dVar, byte b) {
        this.a = b;
        this.b = o7dVar;
    }

    private final void a() {
        o7d o7dVar = this.b;
        o7dVar.g();
        synchronized (o7dVar.a) {
            if (o7dVar.u) {
                return;
            }
            am.g3(new l7d(o7dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l7d.run():void");
    }
}

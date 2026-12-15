package defpackage;
public final class p9d implements Runnable {
    public final byte a;
    public final s9d b;

    public p9d(s9d s9dVar, byte b) {
        this.a = b;
        this.b = s9dVar;
    }

    private final void a() {
        s9d s9dVar = this.b;
        s9dVar.g();
        synchronized (s9dVar.a) {
            if (s9dVar.u) {
                return;
            }
            bm.g3(new p9d(s9dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p9d.run():void");
    }
}

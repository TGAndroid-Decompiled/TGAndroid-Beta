package defpackage;
public final class g9d implements Runnable {
    public final byte a;
    public final j9d b;

    public g9d(j9d j9dVar, byte b) {
        this.a = b;
        this.b = j9dVar;
    }

    private final void a() {
        j9d j9dVar = this.b;
        j9dVar.g();
        synchronized (j9dVar.a) {
            if (j9dVar.u) {
                return;
            }
            bm.g3(new g9d(j9dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g9d.run():void");
    }
}

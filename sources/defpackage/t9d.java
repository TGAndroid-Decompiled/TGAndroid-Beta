package defpackage;
public final class t9d implements Runnable {
    public final byte a;
    public final w9d b;

    public t9d(w9d w9dVar, byte b) {
        this.a = b;
        this.b = w9dVar;
    }

    private final void a() {
        w9d w9dVar = this.b;
        w9dVar.g();
        synchronized (w9dVar.a) {
            if (w9dVar.u) {
                return;
            }
            bm.g3(new t9d(w9dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9d.run():void");
    }
}

package defpackage;
public final class r9d implements Runnable {
    public final byte a;
    public final u9d b;

    public r9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    private final void a() {
        u9d u9dVar = this.b;
        u9dVar.g();
        synchronized (u9dVar.a) {
            if (u9dVar.u) {
                return;
            }
            bm.g3(new r9d(u9dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r9d.run():void");
    }
}

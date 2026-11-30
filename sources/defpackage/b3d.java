package defpackage;
public final class b3d implements Runnable {
    public final byte a;
    public final e3d b;

    public b3d(e3d e3dVar, byte b) {
        this.a = b;
        this.b = e3dVar;
    }

    private final void a() {
        e3d e3dVar = this.b;
        e3dVar.g();
        synchronized (e3dVar.a) {
            if (e3dVar.u) {
                return;
            }
            hl.e3(new b3d(e3dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b3d.run():void");
    }
}

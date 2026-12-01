package defpackage;
public final class b4d implements Runnable {
    public final byte a;
    public final e4d b;

    public b4d(e4d e4dVar, byte b) {
        this.a = b;
        this.b = e4dVar;
    }

    private final void a() {
        e4d e4dVar = this.b;
        e4dVar.g();
        synchronized (e4dVar.a) {
            if (e4dVar.u) {
                return;
            }
            gl.e3(new b4d(e4dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4d.run():void");
    }
}

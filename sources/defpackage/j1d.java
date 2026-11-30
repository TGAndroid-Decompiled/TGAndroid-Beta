package defpackage;
public final class j1d implements Runnable {
    public final byte a;
    public final m1d b;

    public j1d(m1d m1dVar, byte b) {
        this.a = b;
        this.b = m1dVar;
    }

    private final void a() {
        m1d m1dVar = this.b;
        m1dVar.g();
        synchronized (m1dVar.a) {
            if (m1dVar.u) {
                return;
            }
            gl.e3(new j1d(m1dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j1d.run():void");
    }
}

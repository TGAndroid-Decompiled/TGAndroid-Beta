package defpackage;
public final class e4d implements Runnable {
    public final byte a;
    public final h4d b;

    public e4d(h4d h4dVar, byte b) {
        this.a = b;
        this.b = h4dVar;
    }

    private final void a() {
        h4d h4dVar = this.b;
        h4dVar.g();
        synchronized (h4dVar.a) {
            if (h4dVar.u) {
                return;
            }
            gl.e3(new e4d(h4dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e4d.run():void");
    }
}

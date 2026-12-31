package defpackage;
public final class s7g implements Runnable {
    public final byte a;
    public final v7g b;

    public s7g(v7g v7gVar, byte b) {
        this.a = b;
        this.b = v7gVar;
    }

    private final void a() {
        v7g v7gVar = this.b;
        v7gVar.g();
        synchronized (v7gVar.a) {
            if (v7gVar.u) {
                return;
            }
            pm.i3(new s7g(v7gVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7g.run():void");
    }
}

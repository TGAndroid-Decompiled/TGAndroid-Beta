package defpackage;
public final class u1d implements Runnable {
    public final byte a;
    public final x1d b;

    public u1d(x1d x1dVar, byte b) {
        this.a = b;
        this.b = x1dVar;
    }

    private final void a() {
        x1d x1dVar = this.b;
        x1dVar.g();
        synchronized (x1dVar.a) {
            if (x1dVar.u) {
                return;
            }
            hm.d3(new u1d(x1dVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1d.run():void");
    }
}

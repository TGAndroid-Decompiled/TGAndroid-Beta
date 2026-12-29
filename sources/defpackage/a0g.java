package defpackage;
public final class a0g implements Runnable {
    public final byte a;
    public final d0g b;

    public a0g(d0g d0gVar, byte b) {
        this.a = b;
        this.b = d0gVar;
    }

    private final void a() {
        d0g d0gVar = this.b;
        d0gVar.g();
        synchronized (d0gVar.a) {
            if (d0gVar.u) {
                return;
            }
            nm.i3(new a0g(d0gVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0g.run():void");
    }
}

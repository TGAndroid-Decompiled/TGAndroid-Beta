package defpackage;
public final class u5f implements Runnable {
    public final byte a;
    public final x5f b;

    public u5f(x5f x5fVar, byte b) {
        this.a = b;
        this.b = x5fVar;
    }

    private final void a() {
        x5f x5fVar = this.b;
        x5fVar.g();
        synchronized (x5fVar.a) {
            if (x5fVar.u) {
                return;
            }
            an.i3(new u5f(x5fVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u5f.run():void");
    }
}

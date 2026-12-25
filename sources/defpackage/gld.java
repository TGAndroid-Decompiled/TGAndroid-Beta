package defpackage;
public final class gld implements Runnable {
    public final byte a;
    public final kld b;

    public gld(kld kldVar, byte b) {
        this.a = b;
        this.b = kldVar;
    }

    private final void a() {
        kld kldVar = this.b;
        kldVar.g();
        synchronized (kldVar.a) {
            if (kldVar.u) {
                return;
            }
            cn.h3(new gld(kldVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gld.run():void");
    }
}

package defpackage;
public final class akd implements Runnable {
    public final byte a;
    public final dkd b;

    public akd(dkd dkdVar, byte b) {
        this.a = b;
        this.b = dkdVar;
    }

    private final void a() {
        dkd dkdVar = this.b;
        dkdVar.g();
        synchronized (dkdVar.a) {
            if (dkdVar.u) {
                return;
            }
            cm.g3(new akd(dkdVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.akd.run():void");
    }
}

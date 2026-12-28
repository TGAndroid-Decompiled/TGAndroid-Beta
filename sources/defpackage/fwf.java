package defpackage;
public final class fwf implements Runnable {
    public final byte a;
    public final iwf b;

    public fwf(iwf iwfVar, byte b) {
        this.a = b;
        this.b = iwfVar;
    }

    private final void a() {
        iwf iwfVar = this.b;
        iwfVar.g();
        synchronized (iwfVar.a) {
            if (iwfVar.u) {
                return;
            }
            nm.i3(new fwf(iwfVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwf.run():void");
    }
}

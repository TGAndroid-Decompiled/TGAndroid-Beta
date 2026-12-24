package defpackage;
public final class pmd implements Runnable {
    public final byte a;
    public final smd b;

    public pmd(smd smdVar, byte b) {
        this.a = b;
        this.b = smdVar;
    }

    private final void a() {
        smd smdVar = this.b;
        smdVar.g();
        synchronized (smdVar.a) {
            if (smdVar.u) {
                return;
            }
            cn.h3(new pmd(smdVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pmd.run():void");
    }
}

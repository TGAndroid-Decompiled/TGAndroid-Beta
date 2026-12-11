package defpackage;
public final class gdb implements Runnable {
    public final hdb a;

    public gdb(hdb hdbVar) {
        this.a = hdbVar;
    }

    public final void a() {
        hdb hdbVar = this.a;
        if (hdbVar.R) {
            return;
        }
        hdbVar.R = true;
        hdbVar.J.clear();
        hdbVar.K.clear();
        hdbVar.G.clear();
        hdbVar.F.clear();
        hdbVar.H.clear();
        hdbVar.I.clear();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gdb.run():void");
    }
}

package defpackage;
public final class oob implements Runnable {
    public final pob a;

    public oob(pob pobVar) {
        this.a = pobVar;
    }

    public final void a() {
        pob pobVar = this.a;
        if (pobVar.U) {
            return;
        }
        pobVar.U = true;
        pobVar.M.clear();
        pobVar.N.clear();
        pobVar.J.clear();
        pobVar.I.clear();
        pobVar.K.clear();
        pobVar.L.clear();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oob.run():void");
    }
}

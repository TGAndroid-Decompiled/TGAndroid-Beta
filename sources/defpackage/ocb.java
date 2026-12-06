package defpackage;
public final class ocb implements Runnable {
    public final pcb a;

    public ocb(pcb pcbVar) {
        this.a = pcbVar;
    }

    public final void a() {
        pcb pcbVar = this.a;
        if (pcbVar.R) {
            return;
        }
        pcbVar.R = true;
        pcbVar.J.clear();
        pcbVar.K.clear();
        pcbVar.G.clear();
        pcbVar.F.clear();
        pcbVar.H.clear();
        pcbVar.I.clear();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ocb.run():void");
    }
}

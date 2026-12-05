package defpackage;
public final class fcb implements Runnable {
    public final gcb a;

    public fcb(gcb gcbVar) {
        this.a = gcbVar;
    }

    public final void a() {
        gcb gcbVar = this.a;
        if (gcbVar.R) {
            return;
        }
        gcbVar.R = true;
        gcbVar.J.clear();
        gcbVar.K.clear();
        gcbVar.G.clear();
        gcbVar.F.clear();
        gcbVar.H.clear();
        gcbVar.I.clear();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fcb.run():void");
    }
}

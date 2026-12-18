package defpackage;
public final class rmb implements Runnable {
    public final smb a;

    public rmb(smb smbVar) {
        this.a = smbVar;
    }

    public final void a() {
        smb smbVar = this.a;
        if (smbVar.U) {
            return;
        }
        smbVar.U = true;
        smbVar.M.clear();
        smbVar.N.clear();
        smbVar.J.clear();
        smbVar.I.clear();
        smbVar.K.clear();
        smbVar.L.clear();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rmb.run():void");
    }
}

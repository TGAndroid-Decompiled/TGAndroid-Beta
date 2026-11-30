package defpackage;
public final class eyc implements Runnable {
    public final byte a = 1;
    public final gyc b;
    public final fyc c;
    public final vxc d;

    public eyc(gyc gycVar, vxc vxcVar, fyc fycVar) {
        this.b = gycVar;
        this.d = vxcVar;
        this.c = fycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vxc vxcVar = this.d;
        fyc fycVar = this.c;
        gyc gycVar = this.b;
        switch (b) {
            case 0:
                if (vxcVar != null) {
                    gycVar.a(fycVar, vxcVar);
                    return;
                } else if (fycVar.e != null) {
                    gycVar.c(fycVar);
                    return;
                } else {
                    gycVar.e(fycVar);
                    return;
                }
            default:
                gycVar.a(fycVar, vxcVar);
                return;
        }
    }

    public eyc(gyc gycVar, fyc fycVar, vxc vxcVar) {
        this.b = gycVar;
        this.c = fycVar;
        this.d = vxcVar;
    }
}

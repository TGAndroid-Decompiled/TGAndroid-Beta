package defpackage;
public final class p9a implements Runnable {
    public final byte a;
    public final hba b;
    public final fac c;
    public final boolean d;

    public p9a(hba hbaVar, fac facVar, boolean z, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = facVar;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        fac facVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.c0(facVar.id);
                hbaVar.h0(facVar.id, z);
                return;
            case 1:
                hbaVar.c0(facVar.id);
                hbaVar.h0(facVar.id, z);
                return;
            default:
                hbaVar.f0(facVar, z);
                return;
        }
    }
}

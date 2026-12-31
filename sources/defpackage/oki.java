package defpackage;
public final class oki {
    public Object a;
    public nri b;
    public kti c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        nri nriVar = this.b;
        if (nriVar != null) {
            zpi zpiVar = nriVar.b;
            zpiVar.getClass();
            if (obj == null) {
                obj = gii.h;
            }
            if (gii.f.d(zpiVar, null, obj)) {
                gii.d(zpiVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        kti ktiVar;
        nri nriVar = this.b;
        if (nriVar != null) {
            zpi zpiVar = nriVar.b;
            if (!zpiVar.isDone()) {
                if (gii.f.d(zpiVar, null, new ljh(new w3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 3)))) {
                    gii.d(zpiVar);
                }
            }
        }
        if (!this.d && (ktiVar = this.c) != null) {
            ktiVar.i(null);
        }
    }
}

package defpackage;
public final class qif {
    public Object a;
    public qpf b;
    public nrf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        qpf qpfVar = this.b;
        if (qpfVar != null) {
            cof cofVar = qpfVar.b;
            cofVar.getClass();
            if (obj == null) {
                obj = hgf.h;
            }
            if (hgf.f.d(cofVar, null, obj)) {
                hgf.d(cofVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        nrf nrfVar;
        qpf qpfVar = this.b;
        if (qpfVar != null) {
            cof cofVar = qpfVar.b;
            if (!cofVar.isDone()) {
                if (hgf.f.d(cofVar, null, new ihe(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    hgf.d(cofVar);
                }
            }
        }
        if (!this.d && (nrfVar = this.c) != null) {
            nrfVar.i(null);
        }
    }
}

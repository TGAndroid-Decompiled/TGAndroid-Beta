package defpackage;
public final class vef {
    public Object a;
    public vlf b;
    public snf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        vlf vlfVar = this.b;
        if (vlfVar != null) {
            hkf hkfVar = vlfVar.b;
            hkfVar.getClass();
            if (obj == null) {
                obj = mcf.h;
            }
            if (mcf.f.d(hkfVar, null, obj)) {
                mcf.d(hkfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        snf snfVar;
        vlf vlfVar = this.b;
        if (vlfVar != null) {
            hkf hkfVar = vlfVar.b;
            if (!hkfVar.isDone()) {
                if (mcf.f.d(hkfVar, null, new mde(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    mcf.d(hkfVar);
                }
            }
        }
        if (!this.d && (snfVar = this.c) != null) {
            snfVar.i(null);
        }
    }
}

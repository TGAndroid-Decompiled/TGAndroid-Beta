package defpackage;
public final class mhf {
    public Object a;
    public mof b;
    public jqf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        mof mofVar = this.b;
        if (mofVar != null) {
            ymf ymfVar = mofVar.b;
            ymfVar.getClass();
            if (obj == null) {
                obj = dff.h;
            }
            if (dff.f.d(ymfVar, null, obj)) {
                dff.d(ymfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        jqf jqfVar;
        mof mofVar = this.b;
        if (mofVar != null) {
            ymf ymfVar = mofVar.b;
            if (!ymfVar.isDone()) {
                if (dff.f.d(ymfVar, null, new fge(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    dff.d(ymfVar);
                }
            }
        }
        if (!this.d && (jqfVar = this.c) != null) {
            jqfVar.i(null);
        }
    }
}

package defpackage;
public final class pif {
    public Object a;
    public ppf b;
    public mrf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        ppf ppfVar = this.b;
        if (ppfVar != null) {
            bof bofVar = ppfVar.b;
            bofVar.getClass();
            if (obj == null) {
                obj = ggf.h;
            }
            if (ggf.f.d(bofVar, null, obj)) {
                ggf.d(bofVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        mrf mrfVar;
        ppf ppfVar = this.b;
        if (ppfVar != null) {
            bof bofVar = ppfVar.b;
            if (!bofVar.isDone()) {
                if (ggf.f.d(bofVar, null, new hhe(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    ggf.d(bofVar);
                }
            }
        }
        if (!this.d && (mrfVar = this.c) != null) {
            mrfVar.i(null);
        }
    }
}

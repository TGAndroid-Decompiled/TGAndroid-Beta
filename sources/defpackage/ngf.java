package defpackage;
public final class ngf {
    public Object a;
    public nnf b;
    public kpf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        nnf nnfVar = this.b;
        if (nnfVar != null) {
            zlf zlfVar = nnfVar.b;
            zlfVar.getClass();
            if (obj == null) {
                obj = eef.h;
            }
            if (eef.f.d(zlfVar, null, obj)) {
                eef.d(zlfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        kpf kpfVar;
        nnf nnfVar = this.b;
        if (nnfVar != null) {
            zlf zlfVar = nnfVar.b;
            if (!zlfVar.isDone()) {
                if (eef.f.d(zlfVar, null, new gfe(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    eef.d(zlfVar);
                }
            }
        }
        if (!this.d && (kpfVar = this.c) != null) {
            kpfVar.i(null);
        }
    }
}

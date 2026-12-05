package defpackage;
public final class ekf {
    public Object a;
    public erf b;
    public btf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        erf erfVar = this.b;
        if (erfVar != null) {
            qpf qpfVar = erfVar.b;
            qpfVar.getClass();
            if (obj == null) {
                obj = vhf.h;
            }
            if (vhf.f.d(qpfVar, null, obj)) {
                vhf.d(qpfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        btf btfVar;
        erf erfVar = this.b;
        if (erfVar != null) {
            qpf qpfVar = erfVar.b;
            if (!qpfVar.isDone()) {
                if (vhf.f.d(qpfVar, null, new xie(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    vhf.d(qpfVar);
                }
            }
        }
        if (!this.d && (btfVar = this.c) != null) {
            btfVar.i(null);
        }
    }
}

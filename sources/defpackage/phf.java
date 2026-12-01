package defpackage;
public final class phf {
    public Object a;
    public pof b;
    public mqf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        pof pofVar = this.b;
        if (pofVar != null) {
            bnf bnfVar = pofVar.b;
            bnfVar.getClass();
            if (obj == null) {
                obj = gff.h;
            }
            if (gff.f.d(bnfVar, null, obj)) {
                gff.d(bnfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        mqf mqfVar;
        pof pofVar = this.b;
        if (pofVar != null) {
            bnf bnfVar = pofVar.b;
            if (!bnfVar.isDone()) {
                if (gff.f.d(bnfVar, null, new ige(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    gff.d(bnfVar);
                }
            }
        }
        if (!this.d && (mqfVar = this.c) != null) {
            mqfVar.i(null);
        }
    }
}

package defpackage;
public final class i9i {
    public Object a;
    public igi b;
    public fii c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        igi igiVar = this.b;
        if (igiVar != null) {
            uei ueiVar = igiVar.b;
            ueiVar.getClass();
            if (obj == null) {
                obj = a7i.h;
            }
            if (a7i.f.d(ueiVar, null, obj)) {
                a7i.d(ueiVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        fii fiiVar;
        igi igiVar = this.b;
        if (igiVar != null) {
            uei ueiVar = igiVar.b;
            if (!ueiVar.isDone()) {
                if (a7i.f.d(ueiVar, null, new d8h(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    a7i.d(ueiVar);
                }
            }
        }
        if (!this.d && (fiiVar = this.c) != null) {
            fiiVar.i(null);
        }
    }
}

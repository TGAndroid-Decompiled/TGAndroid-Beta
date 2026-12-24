package defpackage;
public final class uzf {
    public Object a;
    public u6g b;
    public r8g c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        u6g u6gVar = this.b;
        if (u6gVar != null) {
            g5g g5gVar = u6gVar.b;
            g5gVar.getClass();
            if (obj == null) {
                obj = mxf.h;
            }
            if (mxf.f.d(g5gVar, null, obj)) {
                mxf.d(g5gVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        r8g r8gVar;
        u6g u6gVar = this.b;
        if (u6gVar != null) {
            g5g g5gVar = u6gVar.b;
            if (!g5gVar.isDone()) {
                if (mxf.f.d(g5gVar, null, new pye(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    mxf.d(g5gVar);
                }
            }
        }
        if (!this.d && (r8gVar = this.c) != null) {
            r8gVar.i(null);
        }
    }
}

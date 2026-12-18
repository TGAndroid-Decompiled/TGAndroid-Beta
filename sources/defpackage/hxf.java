package defpackage;
public final class hxf {
    public Object a;
    public i4g b;
    public f6g c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        i4g i4gVar = this.b;
        if (i4gVar != null) {
            u2g u2gVar = i4gVar.b;
            u2gVar.getClass();
            if (obj == null) {
                obj = zuf.h;
            }
            if (zuf.f.d(u2gVar, null, obj)) {
                zuf.d(u2gVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        f6g f6gVar;
        i4g i4gVar = this.b;
        if (i4gVar != null) {
            u2g u2gVar = i4gVar.b;
            if (!u2gVar.isDone()) {
                if (zuf.f.d(u2gVar, null, new bwe(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    zuf.d(u2gVar);
                }
            }
        }
        if (!this.d && (f6gVar = this.c) != null) {
            f6gVar.i(null);
        }
    }
}

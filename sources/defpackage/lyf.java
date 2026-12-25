package defpackage;
public final class lyf {
    public Object a;
    public l5g b;
    public i7g c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        l5g l5gVar = this.b;
        if (l5gVar != null) {
            x3g x3gVar = l5gVar.b;
            x3gVar.getClass();
            if (obj == null) {
                obj = dwf.h;
            }
            if (dwf.f.d(x3gVar, null, obj)) {
                dwf.d(x3gVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        i7g i7gVar;
        l5g l5gVar = this.b;
        if (l5gVar != null) {
            x3g x3gVar = l5gVar.b;
            if (!x3gVar.isDone()) {
                if (dwf.f.d(x3gVar, null, new gxe(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    dwf.d(x3gVar);
                }
            }
        }
        if (!this.d && (i7gVar = this.c) != null) {
            i7gVar.i(null);
        }
    }
}

package defpackage;
public final class bdi {
    public Object a;
    public cki b;
    public zli c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        cki ckiVar = this.b;
        if (ckiVar != null) {
            oii oiiVar = ckiVar.b;
            oiiVar.getClass();
            if (obj == null) {
                obj = tai.h;
            }
            if (tai.f.d(oiiVar, null, obj)) {
                tai.d(oiiVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        zli zliVar;
        cki ckiVar = this.b;
        if (ckiVar != null) {
            oii oiiVar = ckiVar.b;
            if (!oiiVar.isDone()) {
                if (tai.f.d(oiiVar, null, new xbh(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    tai.d(oiiVar);
                }
            }
        }
        if (!this.d && (zliVar = this.c) != null) {
            zliVar.i(null);
        }
    }
}

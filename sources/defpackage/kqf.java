package defpackage;
public final class kqf {
    public Object a;
    public kxf b;
    public hzf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        kxf kxfVar = this.b;
        if (kxfVar != null) {
            wvf wvfVar = kxfVar.b;
            wvfVar.getClass();
            if (obj == null) {
                obj = bof.h;
            }
            if (bof.f.d(wvfVar, null, obj)) {
                bof.d(wvfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        hzf hzfVar;
        kxf kxfVar = this.b;
        if (kxfVar != null) {
            wvf wvfVar = kxfVar.b;
            if (!wvfVar.isDone()) {
                if (bof.f.d(wvfVar, null, new dpe(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    bof.d(wvfVar);
                }
            }
        }
        if (!this.d && (hzfVar = this.c) != null) {
            hzfVar.i(null);
        }
    }
}

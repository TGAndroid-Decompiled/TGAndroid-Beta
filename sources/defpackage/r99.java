package defpackage;

import org.telegram.ui.ActionBar.e;
public final class r99 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final ubf c;
    public final e d;

    public r99(String str, ubf ubfVar, e eVar) {
        this.b = str;
        this.c = ubfVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ubf ubfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                t99.p(eVar, 0, new r99(str, ubfVar, eVar));
                return;
            default:
                if (str != null) {
                    ubfVar.a(str);
                    return;
                } else {
                    v41.b0(eVar).N(fj6.M0(2131745390, null), fj6.M0(2131751028, null)).j();
                    return;
                }
        }
    }

    public r99(e eVar, String str, ubf ubfVar) {
        this.d = eVar;
        this.b = str;
        this.c = ubfVar;
    }
}

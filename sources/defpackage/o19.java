package defpackage;

import org.telegram.ui.ActionBar.e;
public final class o19 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final gfc c;
    public final e d;

    public o19(String str, gfc gfcVar, e eVar) {
        this.b = str;
        this.c = gfcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        gfc gfcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                q19.p(eVar, 0, new o19(str, gfcVar, eVar));
                return;
            default:
                if (str != null) {
                    gfcVar.a(str);
                    return;
                } else {
                    e31.b0(eVar).N(sc6.M0(2131745581, null), sc6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public o19(e eVar, String str, gfc gfcVar) {
        this.d = eVar;
        this.b = str;
        this.c = gfcVar;
    }
}

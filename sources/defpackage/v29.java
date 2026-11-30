package defpackage;

import org.telegram.ui.ActionBar.e;
public final class v29 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final ngc c;
    public final e d;

    public v29(String str, ngc ngcVar, e eVar) {
        this.b = str;
        this.c = ngcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ngc ngcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                x29.p(eVar, 0, new v29(str, ngcVar, eVar));
                return;
            default:
                if (str != null) {
                    ngcVar.a(str);
                    return;
                } else {
                    e31.b0(eVar).N(xd6.M0(2131745581, null), xd6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public v29(e eVar, String str, ngc ngcVar) {
        this.d = eVar;
        this.b = str;
        this.c = ngcVar;
    }
}

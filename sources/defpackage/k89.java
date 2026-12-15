package defpackage;

import org.telegram.ui.ActionBar.e;
public final class k89 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final xmc c;
    public final e d;

    public k89(String str, xmc xmcVar, e eVar) {
        this.b = str;
        this.c = xmcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        xmc xmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                m89.p(eVar, 0, new k89(str, xmcVar, eVar));
                return;
            default:
                if (str != null) {
                    xmcVar.a(str);
                    return;
                } else {
                    m41.b0(eVar).N(hi6.M0(2131745501, null), hi6.M0(2131751064, null)).j();
                    return;
                }
        }
    }

    public k89(e eVar, String str, xmc xmcVar) {
        this.d = eVar;
        this.b = str;
        this.c = xmcVar;
    }
}

package defpackage;

import org.telegram.ui.ActionBar.e;
public final class h89 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final qmc c;
    public final e d;

    public h89(String str, qmc qmcVar, e eVar) {
        this.b = str;
        this.c = qmcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qmc qmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                j89.p(eVar, 0, new h89(str, qmcVar, eVar));
                return;
            default:
                if (str != null) {
                    qmcVar.a(str);
                    return;
                } else {
                    m41.b0(eVar).N(fi6.M0(2131745501, null), fi6.M0(2131751064, null)).j();
                    return;
                }
        }
    }

    public h89(e eVar, String str, qmc qmcVar) {
        this.d = eVar;
        this.b = str;
        this.c = qmcVar;
    }
}

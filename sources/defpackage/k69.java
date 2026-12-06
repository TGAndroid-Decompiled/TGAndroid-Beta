package defpackage;

import org.telegram.ui.ActionBar.e;
public final class k69 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final mkc c;
    public final e d;

    public k69(String str, mkc mkcVar, e eVar) {
        this.b = str;
        this.c = mkcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        mkc mkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                m69.p(eVar, 0, new k69(str, mkcVar, eVar));
                return;
            default:
                if (str != null) {
                    mkcVar.a(str);
                    return;
                } else {
                    h41.b0(eVar).N(fg6.M0(2131745534, null), fg6.M0(2131751063, null)).j();
                    return;
                }
        }
    }

    public k69(e eVar, String str, mkc mkcVar) {
        this.d = eVar;
        this.b = str;
        this.c = mkcVar;
    }
}

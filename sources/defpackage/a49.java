package defpackage;

import org.telegram.ui.ActionBar.e;
public final class a49 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final vhc c;
    public final e d;

    public a49(String str, vhc vhcVar, e eVar) {
        this.b = str;
        this.c = vhcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        vhc vhcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                d49.p(eVar, 0, new a49(str, vhcVar, eVar));
                return;
            default:
                if (str != null) {
                    vhcVar.a(str);
                    return;
                } else {
                    p31.b0(eVar).N(ue6.M0(2131745579, null), ue6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public a49(e eVar, String str, vhc vhcVar) {
        this.d = eVar;
        this.b = str;
        this.c = vhcVar;
    }
}

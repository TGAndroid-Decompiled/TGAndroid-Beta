package defpackage;

import org.telegram.ui.ActionBar.e;
public final class v39 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final phc c;
    public final e d;

    public v39(String str, phc phcVar, e eVar) {
        this.b = str;
        this.c = phcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        phc phcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                x39.p(eVar, 0, new v39(str, phcVar, eVar));
                return;
            default:
                if (str != null) {
                    phcVar.a(str);
                    return;
                } else {
                    p31.b0(eVar).N(ue6.M0(2131745581, null), ue6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public v39(e eVar, String str, phc phcVar) {
        this.d = eVar;
        this.b = str;
        this.c = phcVar;
    }
}

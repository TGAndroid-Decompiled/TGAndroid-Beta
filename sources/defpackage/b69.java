package defpackage;

import org.telegram.ui.ActionBar.e;
public final class b69 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final fkc c;
    public final e d;

    public b69(String str, fkc fkcVar, e eVar) {
        this.b = str;
        this.c = fkcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        fkc fkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                d69.p(eVar, 0, new b69(str, fkcVar, eVar));
                return;
            default:
                if (str != null) {
                    fkcVar.a(str);
                    return;
                } else {
                    c41.b0(eVar).N(ag6.M0(2131745533, null), ag6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public b69(e eVar, String str, fkc fkcVar) {
        this.d = eVar;
        this.b = str;
        this.c = fkcVar;
    }
}

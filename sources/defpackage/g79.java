package defpackage;

import org.telegram.ui.ActionBar.e;
public final class g79 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final xkc c;
    public final e d;

    public g79(String str, xkc xkcVar, e eVar) {
        this.b = str;
        this.c = xkcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        xkc xkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                i79.p(eVar, 0, new g79(str, xkcVar, eVar));
                return;
            default:
                if (str != null) {
                    xkcVar.a(str);
                    return;
                } else {
                    m41.b0(eVar).N(jh6.M0(2131745517, null), jh6.M0(2131751064, null)).j();
                    return;
                }
        }
    }

    public g79(e eVar, String str, xkc xkcVar) {
        this.d = eVar;
        this.b = str;
        this.c = xkcVar;
    }
}

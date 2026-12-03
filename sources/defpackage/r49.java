package defpackage;

import org.telegram.ui.ActionBar.e;
public final class r49 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final qic c;
    public final e d;

    public r49(String str, qic qicVar, e eVar) {
        this.b = str;
        this.c = qicVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qic qicVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                u49.p(eVar, 0, new r49(str, qicVar, eVar));
                return;
            default:
                if (str != null) {
                    qicVar.a(str);
                    return;
                } else {
                    c41.b0(eVar).N(qf6.M0(2131745573, null), qf6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public r49(e eVar, String str, qic qicVar) {
        this.d = eVar;
        this.b = str;
        this.c = qicVar;
    }
}

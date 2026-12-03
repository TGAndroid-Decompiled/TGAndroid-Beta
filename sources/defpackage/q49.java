package defpackage;

import org.telegram.ui.ActionBar.e;
public final class q49 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final pic c;
    public final e d;

    public q49(String str, pic picVar, e eVar) {
        this.b = str;
        this.c = picVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        pic picVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                t49.p(eVar, 0, new q49(str, picVar, eVar));
                return;
            default:
                if (str != null) {
                    picVar.a(str);
                    return;
                } else {
                    b41.b0(eVar).N(of6.M0(2131745576, null), of6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public q49(e eVar, String str, pic picVar) {
        this.d = eVar;
        this.b = str;
        this.c = picVar;
    }
}

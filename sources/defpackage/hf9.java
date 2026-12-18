package defpackage;

import org.telegram.ui.ActionBar.e;
public final class hf9 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final yvc c;
    public final e d;

    public hf9(String str, yvc yvcVar, e eVar) {
        this.b = str;
        this.c = yvcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        yvc yvcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                jf9.p(eVar, 0, new hf9(str, yvcVar, eVar));
                return;
            default:
                if (str != null) {
                    yvcVar.a(str);
                    return;
                } else {
                    d51.b0(eVar).N(on6.M0(2131745465, null), on6.M0(2131751064, null)).j();
                    return;
                }
        }
    }

    public hf9(e eVar, String str, yvc yvcVar) {
        this.d = eVar;
        this.b = str;
        this.c = yvcVar;
    }
}

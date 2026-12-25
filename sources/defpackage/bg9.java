package defpackage;

import org.telegram.ui.ActionBar.e;
public final class bg9 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final cxc c;
    public final e d;

    public bg9(String str, cxc cxcVar, e eVar) {
        this.b = str;
        this.c = cxcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        cxc cxcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                dg9.p(eVar, 0, new bg9(str, cxcVar, eVar));
                return;
            default:
                if (str != null) {
                    cxcVar.a(str);
                    return;
                } else {
                    b61.b0(eVar).N(uo6.M0(2131745423, null), uo6.M0(2131751028, null)).j();
                    return;
                }
        }
    }

    public bg9(e eVar, String str, cxc cxcVar) {
        this.d = eVar;
        this.b = str;
        this.c = cxcVar;
    }
}

package defpackage;

import org.telegram.ui.ActionBar.e;
public final class i49 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final yjf c;
    public final e d;

    public i49(String str, yjf yjfVar, e eVar) {
        this.b = str;
        this.c = yjfVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        yjf yjfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                l49.p(eVar, 0, new i49(str, yjfVar, eVar));
                return;
            default:
                if (str != null) {
                    yjfVar.a(str);
                    return;
                } else {
                    j41.b0(eVar).N(rf6.M0(2131745390, null), rf6.M0(2131751028, null)).j();
                    return;
                }
        }
    }

    public i49(e eVar, String str, yjf yjfVar) {
        this.d = eVar;
        this.b = str;
        this.c = yjfVar;
    }
}

package defpackage;

import java.util.List;
public final class p8a implements Runnable {
    public final byte a;
    public final jaa b;
    public final String c;
    public final List d;

    public p8a(jaa jaaVar, String str, List list, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                jaaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

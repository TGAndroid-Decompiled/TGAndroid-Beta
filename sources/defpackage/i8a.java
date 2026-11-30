package defpackage;

import java.util.List;
public final class i8a implements Runnable {
    public final byte a;
    public final eaa b;
    public final String c;
    public final List d;

    public i8a(eaa eaaVar, String str, List list, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                eaaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

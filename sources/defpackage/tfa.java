package defpackage;

import java.util.List;
public final class tfa implements Runnable {
    public final byte a;
    public final oha b;
    public final String c;
    public final List d;

    public tfa(oha ohaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                ohaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

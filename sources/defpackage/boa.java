package defpackage;

import java.util.List;
public final class boa implements Runnable {
    public final byte a;
    public final wpa b;
    public final String c;
    public final List d;

    public boa(wpa wpaVar, String str, List list, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                wpaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

package defpackage;

import java.util.List;
public final class p9a implements Runnable {
    public final byte a;
    public final kba b;
    public final String c;
    public final List d;

    public p9a(kba kbaVar, String str, List list, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                kbaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

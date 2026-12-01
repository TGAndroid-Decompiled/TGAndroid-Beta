package defpackage;

import java.util.List;
public final class saa implements Runnable {
    public final byte a;
    public final nca b;
    public final String c;
    public final List d;

    public saa(nca ncaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                ncaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

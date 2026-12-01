package defpackage;

import java.util.List;
public final class paa implements Runnable {
    public final byte a;
    public final kca b;
    public final String c;
    public final List d;

    public paa(kca kcaVar, String str, List list, byte b) {
        this.a = b;
        this.b = kcaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        kca kcaVar = this.b;
        switch (b) {
            case 0:
                kcaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                kcaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

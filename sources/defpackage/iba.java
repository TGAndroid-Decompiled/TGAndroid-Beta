package defpackage;

import java.util.List;
public final class iba implements Runnable {
    public final byte a;
    public final dda b;
    public final String c;
    public final List d;

    public iba(dda ddaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                ddaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

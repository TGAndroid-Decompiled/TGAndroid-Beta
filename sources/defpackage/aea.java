package defpackage;

import java.util.List;
public final class aea implements Runnable {
    public final byte a;
    public final vfa b;
    public final String c;
    public final List d;

    public aea(vfa vfaVar, String str, List list, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                vfaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

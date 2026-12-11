package defpackage;

import java.util.List;
public final class oda implements Runnable {
    public final byte a;
    public final ifa b;
    public final String c;
    public final List d;

    public oda(ifa ifaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                ifaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

package defpackage;

import java.util.List;
public final class qca implements Runnable {
    public final byte a;
    public final kea b;
    public final String c;
    public final List d;

    public qca(kea keaVar, String str, List list, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                keaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

package defpackage;

import java.util.List;
public final class bda implements Runnable {
    public final byte a;
    public final vea b;
    public final String c;
    public final List d;

    public bda(vea veaVar, String str, List list, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                veaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

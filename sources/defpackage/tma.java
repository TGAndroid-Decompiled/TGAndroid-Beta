package defpackage;

import java.util.List;
public final class tma implements Runnable {
    public final byte a;
    public final noa b;
    public final String c;
    public final List d;

    public tma(noa noaVar, String str, List list, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                noaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

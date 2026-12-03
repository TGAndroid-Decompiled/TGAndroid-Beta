package defpackage;

import java.util.List;
public final class hba implements Runnable {
    public final byte a;
    public final cda b;
    public final String c;
    public final List d;

    public hba(cda cdaVar, String str, List list, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                cdaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

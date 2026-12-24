package defpackage;

import java.util.List;
public final class joa implements Runnable {
    public final byte a;
    public final eqa b;
    public final String c;
    public final List d;

    public joa(eqa eqaVar, String str, List list, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                eqaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

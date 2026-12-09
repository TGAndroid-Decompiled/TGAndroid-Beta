package defpackage;

import java.util.List;
public final class vda implements Runnable {
    public final byte a;
    public final qfa b;
    public final String c;
    public final List d;

    public vda(qfa qfaVar, String str, List list, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                qfaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

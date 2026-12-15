package defpackage;

import java.util.List;
public final class vea implements Runnable {
    public final byte a;
    public final qga b;
    public final String c;
    public final List d;

    public vea(qga qgaVar, String str, List list, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                qgaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

package defpackage;

import java.util.List;
public final class jna implements Runnable {
    public final byte a;
    public final epa b;
    public final String c;
    public final List d;

    public jna(epa epaVar, String str, List list, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                epaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

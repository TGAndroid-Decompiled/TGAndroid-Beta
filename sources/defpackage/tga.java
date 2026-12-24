package defpackage;

import java.util.List;
public final class tga implements Runnable {
    public final byte a;
    public final pia b;
    public final String c;
    public final List d;

    public tga(pia piaVar, String str, List list, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                piaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

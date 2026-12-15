package defpackage;

import java.util.List;
public final class sea implements Runnable {
    public final byte a;
    public final nga b;
    public final String c;
    public final List d;

    public sea(nga ngaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                ngaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

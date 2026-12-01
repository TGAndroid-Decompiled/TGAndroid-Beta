package defpackage;

import java.util.List;
public final class taa implements Runnable {
    public final byte a;
    public final oca b;
    public final String c;
    public final List d;

    public taa(oca ocaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                ocaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

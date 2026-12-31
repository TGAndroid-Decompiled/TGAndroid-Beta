package defpackage;

import java.util.List;
public final class m9a implements Runnable {
    public final byte a;
    public final hba b;
    public final String c;
    public final List d;

    public m9a(hba hbaVar, String str, List list, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = str;
        this.d = list;
    }

    @Override
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.r.remove(str);
                list.remove(str);
                return;
            default:
                hbaVar.r.remove(str);
                list.remove(str);
                return;
        }
    }
}

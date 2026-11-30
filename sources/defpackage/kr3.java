package defpackage;

import java.util.ArrayList;
public final class kr3 implements Runnable {
    public final byte a;
    public final ngc b;
    public final ArrayList c;

    public kr3(ngc ngcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(arrayList);
                return;
            default:
                if (ngcVar != null) {
                    ngcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class et3 implements Runnable {
    public final byte a;
    public final mkc b;
    public final ArrayList c;

    public et3(mkc mkcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(arrayList);
                return;
            default:
                if (mkcVar != null) {
                    mkcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}

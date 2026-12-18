package defpackage;

import java.util.ArrayList;
public final class cdb implements Runnable {
    public final byte a;
    public final ddb b;

    public cdb(ddb ddbVar, byte b) {
        this.a = b;
        this.b = ddbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ddb ddbVar = this.b;
        switch (b) {
            case 0:
                ddbVar.r = false;
                ddbVar.invalidate();
                ddbVar.a();
                ddbVar.c();
                return;
            case 1:
                ddbVar.invalidate();
                return;
            default:
                ddbVar.setMessageCell(null);
                ArrayList arrayList = ddbVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bi9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

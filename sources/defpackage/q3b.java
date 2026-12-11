package defpackage;

import java.util.ArrayList;
public final class q3b implements Runnable {
    public final byte a;
    public final r3b b;

    public q3b(r3b r3bVar, byte b) {
        this.a = b;
        this.b = r3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        r3b r3bVar = this.b;
        switch (b) {
            case 0:
                r3bVar.r = false;
                r3bVar.invalidate();
                r3bVar.a();
                r3bVar.c();
                return;
            case 1:
                r3bVar.invalidate();
                return;
            default:
                r3bVar.setMessageCell(null);
                ArrayList arrayList = r3bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((z99) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

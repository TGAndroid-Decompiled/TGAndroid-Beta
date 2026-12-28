package defpackage;

import java.util.ArrayList;
public final class p3b implements Runnable {
    public final byte a;
    public final q3b b;

    public p3b(q3b q3bVar, byte b) {
        this.a = b;
        this.b = q3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        q3b q3bVar = this.b;
        switch (b) {
            case 0:
                q3bVar.r = false;
                q3bVar.invalidate();
                q3bVar.a();
                q3bVar.c();
                return;
            case 1:
                q3bVar.invalidate();
                return;
            default:
                q3bVar.setMessageCell(null);
                ArrayList arrayList = q3bVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pa9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

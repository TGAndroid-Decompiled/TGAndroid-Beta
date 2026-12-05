package defpackage;

import java.util.ArrayList;
public final class q2b implements Runnable {
    public final byte a;
    public final r2b b;

    public q2b(r2b r2bVar, byte b) {
        this.a = b;
        this.b = r2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        r2b r2bVar = this.b;
        switch (b) {
            case 0:
                r2bVar.r = false;
                r2bVar.invalidate();
                r2bVar.a();
                r2bVar.c();
                return;
            case 1:
                r2bVar.invalidate();
                return;
            default:
                r2bVar.setMessageCell(null);
                ArrayList arrayList = r2bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((u89) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class f5b implements Runnable {
    public final byte a;
    public final g5b b;

    public f5b(g5b g5bVar, byte b) {
        this.a = b;
        this.b = g5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        g5b g5bVar = this.b;
        switch (b) {
            case 0:
                g5bVar.r = false;
                g5bVar.invalidate();
                g5bVar.a();
                g5bVar.c();
                return;
            case 1:
                g5bVar.invalidate();
                return;
            default:
                g5bVar.setMessageCell(null);
                ArrayList arrayList = g5bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((db9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

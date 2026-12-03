package defpackage;

import java.util.ArrayList;
public final class c1b implements Runnable {
    public final byte a;
    public final d1b b;

    public c1b(d1b d1bVar, byte b) {
        this.a = b;
        this.b = d1bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        d1b d1bVar = this.b;
        switch (b) {
            case 0:
                d1bVar.r = false;
                d1bVar.invalidate();
                d1bVar.a();
                d1bVar.c();
                return;
            case 1:
                d1bVar.invalidate();
                return;
            default:
                d1bVar.setMessageCell(null);
                ArrayList arrayList = d1bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((k79) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

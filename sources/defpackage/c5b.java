package defpackage;

import java.util.ArrayList;
public final class c5b implements Runnable {
    public final byte a;
    public final d5b b;

    public c5b(d5b d5bVar, byte b) {
        this.a = b;
        this.b = d5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        d5b d5bVar = this.b;
        switch (b) {
            case 0:
                d5bVar.r = false;
                d5bVar.invalidate();
                d5bVar.a();
                d5bVar.c();
                return;
            case 1:
                d5bVar.invalidate();
                return;
            default:
                d5bVar.setMessageCell(null);
                ArrayList arrayList = d5bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ab9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

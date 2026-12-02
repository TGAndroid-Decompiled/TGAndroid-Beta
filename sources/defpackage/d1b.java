package defpackage;

import java.util.ArrayList;
public final class d1b implements Runnable {
    public final byte a;
    public final e1b b;

    public d1b(e1b e1bVar, byte b) {
        this.a = b;
        this.b = e1bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        e1b e1bVar = this.b;
        switch (b) {
            case 0:
                e1bVar.r = false;
                e1bVar.invalidate();
                e1bVar.a();
                e1bVar.c();
                return;
            case 1:
                e1bVar.invalidate();
                return;
            default:
                e1bVar.setMessageCell(null);
                ArrayList arrayList = e1bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((l79) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}

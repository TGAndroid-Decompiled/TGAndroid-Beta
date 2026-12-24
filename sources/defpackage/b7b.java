package defpackage;

import java.util.ArrayList;
public final class b7b implements Runnable {
    public final byte a;
    public final d7b b;

    public b7b(d7b d7bVar, byte b) {
        this.a = b;
        this.b = d7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        d7b d7bVar = this.b;
        switch (b) {
            case 0:
                d7bVar.r = false;
                d7bVar.invalidate();
                d7bVar.a();
                d7bVar.c();
                return;
            case 1:
                d7bVar.invalidate();
                return;
            default:
                d7bVar.setMessageCell(null);
                ArrayList arrayList = d7bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cd9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

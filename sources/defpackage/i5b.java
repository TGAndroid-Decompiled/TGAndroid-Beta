package defpackage;

import java.util.ArrayList;
public final class i5b implements Runnable {
    public final byte a;
    public final j5b b;

    public i5b(j5b j5bVar, byte b) {
        this.a = b;
        this.b = j5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        j5b j5bVar = this.b;
        switch (b) {
            case 0:
                j5bVar.r = false;
                j5bVar.invalidate();
                j5bVar.a();
                j5bVar.c();
                return;
            case 1:
                j5bVar.invalidate();
                return;
            default:
                j5bVar.setMessageCell(null);
                ArrayList arrayList = j5bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gb9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

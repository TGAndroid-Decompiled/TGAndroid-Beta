package defpackage;

import java.util.ArrayList;
public final class u3b implements Runnable {
    public final byte a;
    public final v3b b;

    public u3b(v3b v3bVar, byte b) {
        this.a = b;
        this.b = v3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        v3b v3bVar = this.b;
        switch (b) {
            case 0:
                v3bVar.r = false;
                v3bVar.invalidate();
                v3bVar.a();
                v3bVar.c();
                return;
            case 1:
                v3bVar.invalidate();
                return;
            default:
                v3bVar.setMessageCell(null);
                ArrayList arrayList = v3bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ia9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

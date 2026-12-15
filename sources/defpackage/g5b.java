package defpackage;

import java.util.ArrayList;
public final class g5b implements Runnable {
    public final byte a;
    public final h5b b;

    public g5b(h5b h5bVar, byte b) {
        this.a = b;
        this.b = h5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        h5b h5bVar = this.b;
        switch (b) {
            case 0:
                h5bVar.r = false;
                h5bVar.invalidate();
                h5bVar.a();
                h5bVar.c();
                return;
            case 1:
                h5bVar.invalidate();
                return;
            default:
                h5bVar.setMessageCell(null);
                ArrayList arrayList = h5bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((eb9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

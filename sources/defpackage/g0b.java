package defpackage;

import java.util.ArrayList;
public final class g0b implements Runnable {
    public final byte a;
    public final h0b b;

    public g0b(h0b h0bVar, byte b) {
        this.a = b;
        this.b = h0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        h0b h0bVar = this.b;
        switch (b) {
            case 0:
                h0bVar.r = false;
                h0bVar.invalidate();
                h0bVar.a();
                h0bVar.c();
                return;
            case 1:
                h0bVar.invalidate();
                return;
            default:
                h0bVar.setMessageCell(null);
                ArrayList arrayList = h0bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((o69) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class j0b implements Runnable {
    public final byte a;
    public final k0b b;

    public j0b(k0b k0bVar, byte b) {
        this.a = b;
        this.b = k0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        k0b k0bVar = this.b;
        switch (b) {
            case 0:
                k0bVar.r = false;
                k0bVar.invalidate();
                k0bVar.a();
                k0bVar.c();
                return;
            case 1:
                k0bVar.invalidate();
                return;
            default:
                k0bVar.setMessageCell(null);
                ArrayList arrayList = k0bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((r69) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}

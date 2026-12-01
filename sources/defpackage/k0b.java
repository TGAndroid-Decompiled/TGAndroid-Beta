package defpackage;

import java.util.ArrayList;
public final class k0b implements Runnable {
    public final byte a;
    public final l0b b;

    public k0b(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                l0bVar.r = false;
                l0bVar.invalidate();
                l0bVar.a();
                l0bVar.c();
                return;
            case 1:
                l0bVar.invalidate();
                return;
            default:
                l0bVar.setMessageCell(null);
                ArrayList arrayList = l0bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((t69) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}

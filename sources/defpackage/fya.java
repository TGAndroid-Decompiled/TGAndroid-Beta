package defpackage;

import java.util.ArrayList;
public final class fya implements Runnable {
    public final byte a;
    public final gya b;

    public fya(gya gyaVar, byte b) {
        this.a = b;
        this.b = gyaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        gya gyaVar = this.b;
        switch (b) {
            case 0:
                gyaVar.r = false;
                gyaVar.invalidate();
                gyaVar.a();
                gyaVar.c();
                return;
            case 1:
                gyaVar.invalidate();
                return;
            default:
                gyaVar.setMessageCell(null);
                ArrayList arrayList = gyaVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((q49) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}

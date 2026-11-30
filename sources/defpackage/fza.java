package defpackage;

import java.util.ArrayList;
public final class fza implements Runnable {
    public final byte a;
    public final gza b;

    public fza(gza gzaVar, byte b) {
        this.a = b;
        this.b = gzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        gza gzaVar = this.b;
        switch (b) {
            case 0:
                gzaVar.r = false;
                gzaVar.invalidate();
                gzaVar.a();
                gzaVar.c();
                return;
            case 1:
                gzaVar.invalidate();
                return;
            default:
                gzaVar.setMessageCell(null);
                ArrayList arrayList = gzaVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((p59) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}

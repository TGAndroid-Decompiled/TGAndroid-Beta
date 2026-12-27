package defpackage;

import java.util.ArrayList;
public final class teb implements Runnable {
    public final byte a;
    public final ueb b;

    public teb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                uebVar.r = false;
                uebVar.invalidate();
                uebVar.a();
                uebVar.c();
                return;
            case 1:
                uebVar.invalidate();
                return;
            default:
                uebVar.setMessageCell(null);
                ArrayList arrayList = uebVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qj9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

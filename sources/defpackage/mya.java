package defpackage;

import java.util.ArrayList;
public final class mya implements Runnable {
    public final byte a;
    public final nya b;

    public mya(nya nyaVar, byte b) {
        this.a = b;
        this.b = nyaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        nya nyaVar = this.b;
        switch (b) {
            case 0:
                nyaVar.r = false;
                nyaVar.invalidate();
                nyaVar.a();
                nyaVar.c();
                return;
            case 1:
                nyaVar.invalidate();
                return;
            default:
                nyaVar.setMessageCell(null);
                ArrayList arrayList = nyaVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((a79) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}

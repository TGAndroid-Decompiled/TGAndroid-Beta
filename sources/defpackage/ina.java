package defpackage;

import java.util.ArrayList;
public final class ina implements Runnable {
    public final byte a;
    public final wpa b;
    public final long c;
    public final ArrayList d;

    public ina(wpa wpaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().y3(arrayList, j);
                return;
            case 1:
                wpaVar.getMessagesController().y3(arrayList, j);
                return;
            default:
                wpaVar.getMessagesController().y3(arrayList, j);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class a8a implements Runnable {
    public final byte a;
    public final eaa b;
    public final long c;
    public final ArrayList d;

    public a8a(eaa eaaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                eaaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                eaaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class qma implements Runnable {
    public final byte a;
    public final epa b;
    public final long c;
    public final ArrayList d;

    public qma(epa epaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.getMessagesController().y3(arrayList, j);
                return;
            case 1:
                epaVar.getMessagesController().y3(arrayList, j);
                return;
            default:
                epaVar.getMessagesController().y3(arrayList, j);
                return;
        }
    }
}

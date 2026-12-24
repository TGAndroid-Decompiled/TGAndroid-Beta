package defpackage;

import java.util.ArrayList;
public final class aga implements Runnable {
    public final byte a;
    public final pia b;
    public final long c;
    public final ArrayList d;

    public aga(pia piaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getMessagesController().v3(arrayList, j);
                return;
            case 1:
                piaVar.getMessagesController().v3(arrayList, j);
                return;
            default:
                piaVar.getMessagesController().v3(arrayList, j);
                return;
        }
    }
}

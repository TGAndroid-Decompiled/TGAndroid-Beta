package defpackage;

import java.util.ArrayList;
public final class afa implements Runnable {
    public final byte a;
    public final oha b;
    public final long c;
    public final ArrayList d;

    public afa(oha ohaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().w3(arrayList, j);
                return;
            case 1:
                ohaVar.getMessagesController().w3(arrayList, j);
                return;
            default:
                ohaVar.getMessagesController().w3(arrayList, j);
                return;
        }
    }
}

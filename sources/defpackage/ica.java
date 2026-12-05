package defpackage;

import java.util.ArrayList;
public final class ica implements Runnable {
    public final byte a;
    public final kea b;
    public final long c;
    public final ArrayList d;

    public ica(kea keaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                keaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                keaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
public final class h9a implements Runnable {
    public final byte a;
    public final kba b;
    public final long c;
    public final ArrayList d;

    public h9a(kba kbaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                kbaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                kbaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

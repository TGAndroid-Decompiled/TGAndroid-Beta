package defpackage;

import java.util.ArrayList;
public final class kaa implements Runnable {
    public final byte a;
    public final nca b;
    public final long c;
    public final ArrayList d;

    public kaa(nca ncaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                ncaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                ncaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

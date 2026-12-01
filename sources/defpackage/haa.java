package defpackage;

import java.util.ArrayList;
public final class haa implements Runnable {
    public final byte a;
    public final kca b;
    public final long c;
    public final ArrayList d;

    public haa(kca kcaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kcaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        kca kcaVar = this.b;
        switch (b) {
            case 0:
                kcaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                kcaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                kcaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

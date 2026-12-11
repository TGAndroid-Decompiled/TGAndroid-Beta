package defpackage;

import java.util.ArrayList;
public final class gda implements Runnable {
    public final byte a;
    public final ifa b;
    public final long c;
    public final ArrayList d;

    public gda(ifa ifaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                ifaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                ifaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

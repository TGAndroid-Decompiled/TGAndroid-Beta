package defpackage;

import java.util.ArrayList;
public final class nea implements Runnable {
    public final byte a;
    public final qga b;
    public final long c;
    public final ArrayList d;

    public nea(qga qgaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                qgaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                qgaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

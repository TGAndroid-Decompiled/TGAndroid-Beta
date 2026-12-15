package defpackage;

import java.util.ArrayList;
public final class qea implements Runnable {
    public final byte a;
    public final tga b;
    public final long c;
    public final ArrayList d;

    public qea(tga tgaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                tgaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                tgaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

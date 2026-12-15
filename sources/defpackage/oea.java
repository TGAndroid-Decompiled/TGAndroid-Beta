package defpackage;

import java.util.ArrayList;
public final class oea implements Runnable {
    public final byte a;
    public final rga b;
    public final long c;
    public final ArrayList d;

    public oea(rga rgaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                rgaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                rgaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

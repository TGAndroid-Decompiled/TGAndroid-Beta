package defpackage;

import java.util.ArrayList;
public final class aba implements Runnable {
    public final byte a;
    public final dda b;
    public final long c;
    public final ArrayList d;

    public aba(dda ddaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.getMessagesController().s3(arrayList, j);
                return;
            case 1:
                ddaVar.getMessagesController().s3(arrayList, j);
                return;
            default:
                ddaVar.getMessagesController().s3(arrayList, j);
                return;
        }
    }
}

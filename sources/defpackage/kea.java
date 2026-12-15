package defpackage;

import java.util.ArrayList;
public final class kea implements Runnable {
    public final byte a;
    public final nga b;
    public final long c;
    public final ArrayList d;

    public kea(nga ngaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                ngaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                ngaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

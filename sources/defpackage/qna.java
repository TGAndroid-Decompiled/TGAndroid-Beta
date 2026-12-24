package defpackage;

import java.util.ArrayList;
public final class qna implements Runnable {
    public final byte a;
    public final eqa b;
    public final long c;
    public final ArrayList d;

    public qna(eqa eqaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().x3(arrayList, j);
                return;
            case 1:
                eqaVar.getMessagesController().x3(arrayList, j);
                return;
            default:
                eqaVar.getMessagesController().x3(arrayList, j);
                return;
        }
    }
}

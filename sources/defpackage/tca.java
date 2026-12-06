package defpackage;

import java.util.ArrayList;
public final class tca implements Runnable {
    public final byte a;
    public final vea b;
    public final long c;
    public final ArrayList d;

    public tca(vea veaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                veaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                veaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

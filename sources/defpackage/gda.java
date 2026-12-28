package defpackage;

import java.util.ArrayList;
public final class gda implements Runnable {
    public final byte a;
    public final vfa b;
    public final long c;
    public final ArrayList d;

    public gda(vfa vfaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().y3(arrayList, j);
                return;
            case 1:
                vfaVar.getMessagesController().y3(arrayList, j);
                return;
            default:
                vfaVar.getMessagesController().y3(arrayList, j);
                return;
        }
    }
}

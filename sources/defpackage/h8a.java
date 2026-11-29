package defpackage;

import java.util.ArrayList;
public final class h8a implements Runnable {
    public final byte a;
    public final jaa b;
    public final long c;
    public final ArrayList d;

    public h8a(jaa jaaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.getMessagesController().u3(arrayList, j);
                return;
            case 1:
                jaaVar.getMessagesController().u3(arrayList, j);
                return;
            default:
                jaaVar.getMessagesController().u3(arrayList, j);
                return;
        }
    }
}

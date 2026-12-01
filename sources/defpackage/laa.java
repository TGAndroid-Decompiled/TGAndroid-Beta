package defpackage;

import java.util.ArrayList;
public final class laa implements Runnable {
    public final byte a;
    public final oca b;
    public final long c;
    public final ArrayList d;

    public laa(oca ocaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                ocaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                ocaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}

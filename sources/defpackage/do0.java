package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class do0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final qic e;

    public do0(TLRPC.Chat chat, int i, ArrayList arrayList, qic qicVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = qicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qic qicVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    lo0.o(i, arrayList);
                }
                qicVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    lo0.o(i, arrayList);
                }
                qicVar.a(arrayList);
                return;
        }
    }
}

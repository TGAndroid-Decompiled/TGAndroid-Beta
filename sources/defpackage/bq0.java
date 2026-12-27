package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bq0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final qhe e;

    public bq0(TLRPC.Chat chat, int i, ArrayList arrayList, qhe qheVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = qheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    jq0.o(i, arrayList);
                }
                qheVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    jq0.o(i, arrayList);
                }
                qheVar.a(arrayList);
                return;
        }
    }
}

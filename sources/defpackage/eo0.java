package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class eo0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final fkc e;

    public eo0(TLRPC.Chat chat, int i, ArrayList arrayList, fkc fkcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    mo0.o(i, arrayList);
                }
                fkcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    mo0.o(i, arrayList);
                }
                fkcVar.a(arrayList);
                return;
        }
    }
}

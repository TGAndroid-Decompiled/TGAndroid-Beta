package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class do0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final pic e;

    public do0(TLRPC.Chat chat, int i, ArrayList arrayList, pic picVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = picVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pic picVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    lo0.o(i, arrayList);
                }
                picVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    lo0.o(i, arrayList);
                }
                picVar.a(arrayList);
                return;
        }
    }
}

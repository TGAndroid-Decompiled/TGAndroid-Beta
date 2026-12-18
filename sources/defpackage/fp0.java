package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fp0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final yvc e;

    public fp0(TLRPC.Chat chat, int i, ArrayList arrayList, yvc yvcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = yvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    np0.o(i, arrayList);
                }
                yvcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    np0.o(i, arrayList);
                }
                yvcVar.a(arrayList);
                return;
        }
    }
}

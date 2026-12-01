package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rn0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final shc e;

    public rn0(TLRPC.Chat chat, int i, ArrayList arrayList, shc shcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = shcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        shc shcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                shcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                shcVar.a(arrayList);
                return;
        }
    }
}

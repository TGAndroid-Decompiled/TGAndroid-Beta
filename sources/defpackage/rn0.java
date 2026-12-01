package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rn0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final phc e;

    public rn0(TLRPC.Chat chat, int i, ArrayList arrayList, phc phcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = phcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        phc phcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                phcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                phcVar.a(arrayList);
                return;
        }
    }
}

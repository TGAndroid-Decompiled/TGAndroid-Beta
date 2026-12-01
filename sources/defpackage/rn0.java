package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rn0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final vhc e;

    public rn0(TLRPC.Chat chat, int i, ArrayList arrayList, vhc vhcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = vhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                vhcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                vhcVar.a(arrayList);
                return;
        }
    }
}

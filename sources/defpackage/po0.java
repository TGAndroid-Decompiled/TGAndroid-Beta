package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class po0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final qmc e;

    public po0(TLRPC.Chat chat, int i, ArrayList arrayList, qmc qmcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                qmcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                qmcVar.a(arrayList);
                return;
        }
    }
}

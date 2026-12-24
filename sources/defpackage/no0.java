package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class no0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final cqc e;

    public no0(TLRPC.Chat chat, int i, ArrayList arrayList, cqc cqcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = cqcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    vo0.o(i, arrayList);
                }
                cqcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    vo0.o(i, arrayList);
                }
                cqcVar.a(arrayList);
                return;
        }
    }
}

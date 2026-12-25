package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class eq0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final cxc e;

    public eq0(TLRPC.Chat chat, int i, ArrayList arrayList, cxc cxcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = cxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    mq0.o(i, arrayList);
                }
                cxcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    mq0.o(i, arrayList);
                }
                cxcVar.a(arrayList);
                return;
        }
    }
}

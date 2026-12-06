package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jo0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final mkc e;

    public jo0(TLRPC.Chat chat, int i, ArrayList arrayList, mkc mkcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = mkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    ro0.o(i, arrayList);
                }
                mkcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    ro0.o(i, arrayList);
                }
                mkcVar.a(arrayList);
                return;
        }
    }
}

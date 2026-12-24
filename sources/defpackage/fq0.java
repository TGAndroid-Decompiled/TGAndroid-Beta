package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fq0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final kyc e;

    public fq0(TLRPC.Chat chat, int i, ArrayList arrayList, kyc kycVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = kycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    nq0.o(i, arrayList);
                }
                kycVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    nq0.o(i, arrayList);
                }
                kycVar.a(arrayList);
                return;
        }
    }
}

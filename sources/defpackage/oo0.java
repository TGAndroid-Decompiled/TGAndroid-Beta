package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class oo0 implements Runnable {
    public final byte a;
    public final TLRPC.Chat b;
    public final int c;
    public final ArrayList d;
    public final glc e;

    public oo0(TLRPC.Chat chat, int i, ArrayList arrayList, glc glcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = glcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        glc glcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    wo0.o(i, arrayList);
                }
                glcVar.a(arrayList);
                return;
            default:
                if (chat == null) {
                    wo0.o(i, arrayList);
                }
                glcVar.a(arrayList);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pw6 implements xkc {
    public final byte a;
    public final rx6 b;
    public final TLRPC.StickerSet c;

    public pw6(rx6 rx6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = rx6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        rx6 rx6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                rx6Var.h1(stickerSet.id, false);
                return;
            default:
                rx6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

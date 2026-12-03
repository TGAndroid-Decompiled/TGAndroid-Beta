package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gv6 implements qic {
    public final byte a;
    public final iw6 b;
    public final TLRPC.StickerSet c;

    public gv6(iw6 iw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = iw6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        iw6 iw6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                iw6Var.h1(stickerSet.id, false);
                return;
            default:
                iw6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gt6 implements rfc {
    public final byte a;
    public final iu6 b;
    public final TLRPC.StickerSet c;

    public gt6(iu6 iu6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        iu6 iu6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                iu6Var.h1(stickerSet.id, false);
                return;
            default:
                iu6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

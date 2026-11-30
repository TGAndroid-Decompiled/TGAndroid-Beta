package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ms6 implements gfc {
    public final byte a;
    public final ot6 b;
    public final TLRPC.StickerSet c;

    public ms6(ot6 ot6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = ot6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        ot6 ot6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                ot6Var.h1(stickerSet.id, false);
                return;
            default:
                ot6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

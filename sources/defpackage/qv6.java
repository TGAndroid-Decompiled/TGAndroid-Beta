package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qv6 implements fkc {
    public final byte a;
    public final sw6 b;
    public final TLRPC.StickerSet c;

    public qv6(sw6 sw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        sw6 sw6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                sw6Var.h1(stickerSet.id, false);
                return;
            default:
                sw6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

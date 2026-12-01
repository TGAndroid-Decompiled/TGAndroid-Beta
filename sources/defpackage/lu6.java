package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lu6 implements vhc {
    public final byte a;
    public final nv6 b;
    public final TLRPC.StickerSet c;

    public lu6(nv6 nv6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        nv6 nv6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                nv6Var.h1(stickerSet.id, false);
                return;
            default:
                nv6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

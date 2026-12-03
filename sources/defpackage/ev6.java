package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ev6 implements pic {
    public final byte a;
    public final gw6 b;
    public final TLRPC.StickerSet c;

    public ev6(gw6 gw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = gw6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        gw6 gw6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                gw6Var.h1(stickerSet.id, false);
                return;
            default:
                gw6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

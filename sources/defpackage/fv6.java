package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fv6 implements qic {
    public final byte a;
    public final hw6 b;
    public final TLRPC.StickerSet c;

    public fv6(hw6 hw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = hw6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        hw6 hw6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                hw6Var.h1(stickerSet.id, false);
                return;
            default:
                hw6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

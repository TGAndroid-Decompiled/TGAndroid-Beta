package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kx6 implements qmc {
    public final byte a;
    public final my6 b;
    public final TLRPC.StickerSet c;

    public kx6(my6 my6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        my6 my6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                my6Var.h1(stickerSet.id, false);
                return;
            default:
                my6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

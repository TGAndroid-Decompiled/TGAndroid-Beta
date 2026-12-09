package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bx6 implements glc {
    public final byte a;
    public final dy6 b;
    public final TLRPC.StickerSet c;

    public bx6(dy6 dy6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = dy6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        dy6 dy6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                dy6Var.h1(stickerSet.id, false);
                return;
            default:
                dy6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

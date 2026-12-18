package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i37 implements yvc {
    public final byte a;
    public final l47 b;
    public final TLRPC.StickerSet c;

    public i37(l47 l47Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = l47Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        l47 l47Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                l47Var.h1(stickerSet.id, false);
                return;
            default:
                l47Var.i1(stickerSet.id, false);
                return;
        }
    }
}

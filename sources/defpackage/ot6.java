package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ot6 implements ngc {
    public final byte a;
    public final qu6 b;
    public final TLRPC.StickerSet c;

    public ot6(qu6 qu6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = qu6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        qu6 qu6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                qu6Var.h1(stickerSet.id, false);
                return;
            default:
                qu6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

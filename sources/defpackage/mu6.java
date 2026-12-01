package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mu6 implements shc {
    public final byte a;
    public final ov6 b;
    public final TLRPC.StickerSet c;

    public mu6(ov6 ov6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = ov6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        ov6 ov6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                ov6Var.h1(stickerSet.id, false);
                return;
            default:
                ov6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ox6 implements zmc {
    public final byte a;
    public final qy6 b;
    public final TLRPC.StickerSet c;

    public ox6(qy6 qy6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = qy6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        qy6 qy6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                qy6Var.h1(stickerSet.id, false);
                return;
            default:
                qy6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

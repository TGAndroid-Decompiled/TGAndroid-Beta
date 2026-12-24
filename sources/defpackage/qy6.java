package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qy6 implements cqc {
    public final byte a;
    public final uz6 b;
    public final TLRPC.StickerSet c;

    public qy6(uz6 uz6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        uz6 uz6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                uz6Var.i1(stickerSet.id, false);
                return;
            default:
                uz6Var.j1(stickerSet.id, false);
                return;
        }
    }
}

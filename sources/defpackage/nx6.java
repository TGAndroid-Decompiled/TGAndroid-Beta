package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nx6 implements xmc {
    public final byte a;
    public final py6 b;
    public final TLRPC.StickerSet c;

    public nx6(py6 py6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        py6 py6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                py6Var.h1(stickerSet.id, false);
                return;
            default:
                py6Var.i1(stickerSet.id, false);
                return;
        }
    }
}

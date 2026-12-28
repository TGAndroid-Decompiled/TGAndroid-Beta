package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class px6 implements d8f {
    public final byte a;
    public final sy6 b;
    public final TLRPC.StickerSet c;

    public px6(sy6 sy6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        sy6 sy6Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                sy6Var.i1(stickerSet.id, false);
                return;
            default:
                sy6Var.j1(stickerSet.id, false);
                return;
        }
    }
}

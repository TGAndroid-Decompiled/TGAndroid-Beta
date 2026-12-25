package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e47 implements cxc {
    public final byte a;
    public final i57 b;
    public final TLRPC.StickerSet c;

    public e47(i57 i57Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        i57 i57Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                i57Var.i1(stickerSet.id, false);
                return;
            default:
                i57Var.j1(stickerSet.id, false);
                return;
        }
    }
}

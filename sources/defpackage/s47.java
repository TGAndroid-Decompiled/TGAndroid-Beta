package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s47 implements kyc {
    public final byte a;
    public final x57 b;
    public final TLRPC.StickerSet c;

    public s47(x57 x57Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        x57 x57Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                x57Var.i1(stickerSet.id, false);
                return;
            default:
                x57Var.j1(stickerSet.id, false);
                return;
        }
    }
}

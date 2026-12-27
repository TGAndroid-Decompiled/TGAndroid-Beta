package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l47 implements qhe {
    public final byte a;
    public final q57 b;
    public final TLRPC.StickerSet c;

    public l47(q57 q57Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = stickerSet;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        q57 q57Var = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                q57Var.i1(stickerSet.id, false);
                return;
            default:
                q57Var.j1(stickerSet.id, false);
                return;
        }
    }
}

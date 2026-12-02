package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l24 extends o04 {
    public final TLRPC.StickerSet M1;
    public final r44 N1;

    public l24(r44 r44Var, e eVar, Context context, stb stbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, stbVar, arrayList);
        this.N1 = r44Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        r44 r44Var = this.N1;
        ArrayList arrayList = r44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        r44Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

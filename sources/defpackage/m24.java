package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class m24 extends p04 {
    public final TLRPC.StickerSet M1;
    public final s44 N1;

    public m24(s44 s44Var, e eVar, Context context, stb stbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, stbVar, arrayList);
        this.N1 = s44Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        s44 s44Var = this.N1;
        ArrayList arrayList = s44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        s44Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

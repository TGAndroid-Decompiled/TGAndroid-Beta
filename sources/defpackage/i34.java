package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i34 extends l14 {
    public final TLRPC.StickerSet M1;
    public final o54 N1;

    public i34(o54 o54Var, e eVar, Context context, yxb yxbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, yxbVar, arrayList);
        this.N1 = o54Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        o54 o54Var = this.N1;
        ArrayList arrayList = o54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        o54Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

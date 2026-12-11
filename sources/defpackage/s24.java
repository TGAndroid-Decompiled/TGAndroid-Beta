package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s24 extends w04 {
    public final TLRPC.StickerSet M1;
    public final y44 N1;

    public s24(y44 y44Var, e eVar, Context context, ewb ewbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, ewbVar, arrayList);
        this.N1 = y44Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        y44 y44Var = this.N1;
        ArrayList arrayList = y44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        y44Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

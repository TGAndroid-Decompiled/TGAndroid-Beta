package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q14 extends tz3 {
    public final TLRPC.StickerSet M1;
    public final w34 N1;

    public q14(w34 w34Var, e eVar, Context context, vsb vsbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, vsbVar, arrayList);
        this.N1 = w34Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        w34 w34Var = this.N1;
        ArrayList arrayList = w34Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        w34Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

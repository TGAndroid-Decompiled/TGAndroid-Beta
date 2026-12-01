package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r14 extends uz3 {
    public final TLRPC.StickerSet M1;
    public final x34 N1;

    public r14(x34 x34Var, e eVar, Context context, ysb ysbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, ysbVar, arrayList);
        this.N1 = x34Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        x34 x34Var = this.N1;
        ArrayList arrayList = x34Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        x34Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

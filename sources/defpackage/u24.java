package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u24 extends y04 {
    public final TLRPC.StickerSet M1;
    public final a54 N1;

    public u24(a54 a54Var, e eVar, Context context, iwb iwbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, iwbVar, arrayList);
        this.N1 = a54Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        a54 a54Var = this.N1;
        ArrayList arrayList = a54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        a54Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

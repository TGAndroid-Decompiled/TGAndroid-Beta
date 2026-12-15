package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g34 extends j14 {
    public final TLRPC.StickerSet M1;
    public final m54 N1;

    public g34(m54 m54Var, e eVar, Context context, rxb rxbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, rxbVar, arrayList);
        this.N1 = m54Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        m54 m54Var = this.N1;
        ArrayList arrayList = m54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        m54Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

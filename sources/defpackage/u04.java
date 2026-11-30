package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u04 extends xy3 {
    public final TLRPC.StickerSet Q1;
    public final a34 R1;

    public u04(a34 a34Var, e eVar, Context context, trb trbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, trbVar, arrayList);
        this.R1 = a34Var;
        this.Q1 = stickerSet;
    }

    @Override
    public final void G0(boolean z) {
        a34 a34Var = this.R1;
        ArrayList arrayList = a34Var.q1;
        TLRPC.StickerSet stickerSet = this.Q1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        a34Var.T();
    }

    @Override
    public final void dismiss() {
        this.R1.w2 = false;
        super.dismiss();
    }
}

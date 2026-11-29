package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n14 extends qz3 {
    public final TLRPC.StickerSet Q1;
    public final t34 R1;

    public n14(t34 t34Var, e eVar, Context context, wqb wqbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, wqbVar, arrayList);
        this.R1 = t34Var;
        this.Q1 = stickerSet;
    }

    @Override
    public final void G0(boolean z) {
        t34 t34Var = this.R1;
        ArrayList arrayList = t34Var.q1;
        TLRPC.StickerSet stickerSet = this.Q1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        t34Var.T();
    }

    @Override
    public final void dismiss() {
        this.R1.w2 = false;
        super.dismiss();
    }
}

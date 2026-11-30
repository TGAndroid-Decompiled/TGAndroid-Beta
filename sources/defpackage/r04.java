package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r04 extends uy3 {
    public final TLRPC.StickerSet Q1;
    public final x24 R1;

    public r04(x24 x24Var, e eVar, Context context, kqb kqbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, kqbVar, arrayList);
        this.R1 = x24Var;
        this.Q1 = stickerSet;
    }

    @Override
    public final void G0(boolean z) {
        x24 x24Var = this.R1;
        ArrayList arrayList = x24Var.q1;
        TLRPC.StickerSet stickerSet = this.Q1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        x24Var.T();
    }

    @Override
    public final void dismiss() {
        this.R1.w2 = false;
        super.dismiss();
    }
}

package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t34 extends e24 {
    public final TLRPC.StickerSet P1;
    public final t54 Q1;

    public t34(t54 t54Var, e eVar, Context context, wie wieVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, wieVar, arrayList);
        this.Q1 = t54Var;
        this.P1 = stickerSet;
    }

    @Override
    public final void B0(boolean z) {
        t54 t54Var = this.Q1;
        ArrayList arrayList = t54Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        t54Var.T();
    }

    @Override
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}

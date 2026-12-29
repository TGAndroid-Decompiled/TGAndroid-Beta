package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u34 extends f24 {
    public final TLRPC.StickerSet P1;
    public final u54 Q1;

    public u34(u54 u54Var, e eVar, Context context, ule uleVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, uleVar, arrayList);
        this.Q1 = u54Var;
        this.P1 = stickerSet;
    }

    @Override
    public final void B0(boolean z) {
        u54 u54Var = this.Q1;
        ArrayList arrayList = u54Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        u54Var.T();
    }

    @Override
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}

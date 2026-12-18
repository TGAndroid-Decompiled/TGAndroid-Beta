package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d64 extends h44 {
    public final TLRPC.StickerSet P1;
    public final i84 Q1;

    public d64(i84 i84Var, e eVar, Context context, f6c f6cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, f6cVar, arrayList);
        this.Q1 = i84Var;
        this.P1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        i84 i84Var = this.Q1;
        ArrayList arrayList = i84Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        i84Var.T();
    }

    @Override
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}

package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i74 extends m54 {
    public final TLRPC.StickerSet P1;
    public final n94 Q1;

    public i74(n94 n94Var, e eVar, Context context, z6c z6cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, z6cVar, arrayList);
        this.Q1 = n94Var;
        this.P1 = stickerSet;
    }

    @Override
    public final void B0(boolean z) {
        n94 n94Var = this.Q1;
        ArrayList arrayList = n94Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        n94Var.T();
    }

    @Override
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}

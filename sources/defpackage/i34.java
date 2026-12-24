package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i34 extends l14 {
    public final TLRPC.StickerSet M1;
    public final n54 N1;

    public i34(n54 n54Var, e eVar, Context context, k0c k0cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, k0cVar, arrayList);
        this.N1 = n54Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void B0(boolean z) {
        n54 n54Var = this.N1;
        ArrayList arrayList = n54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        n54Var.T();
    }

    @Override
    public final void dismiss() {
        this.N1.v2 = false;
        super.dismiss();
    }
}

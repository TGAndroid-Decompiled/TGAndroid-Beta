package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j34 extends m14 {
    public final TLRPC.StickerSet M1;
    public final p54 N1;

    public j34(p54 p54Var, e eVar, Context context, ayb aybVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, aybVar, arrayList);
        this.N1 = p54Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        p54 p54Var = this.N1;
        ArrayList arrayList = p54Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        p54Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

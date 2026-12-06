package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q24 extends t04 {
    public final TLRPC.StickerSet M1;
    public final w44 N1;

    public q24(w44 w44Var, e eVar, Context context, nvb nvbVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, nvbVar, arrayList);
        this.N1 = w44Var;
        this.M1 = stickerSet;
    }

    @Override
    public final void A0(boolean z) {
        w44 w44Var = this.N1;
        ArrayList arrayList = w44Var.q1;
        TLRPC.StickerSet stickerSet = this.M1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        w44Var.U();
    }

    @Override
    public final void dismiss() {
        this.N1.w2 = false;
        super.dismiss();
    }
}

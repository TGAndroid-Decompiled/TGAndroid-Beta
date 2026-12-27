package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e74 extends i54 {
    public final TLRPC.StickerSet P1;
    public final j94 Q1;

    public e74(j94 j94Var, e eVar, Context context, krd krdVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, krdVar, arrayList);
        this.Q1 = j94Var;
        this.P1 = stickerSet;
    }

    @Override
    public final void B0(boolean z) {
        j94 j94Var = this.Q1;
        ArrayList arrayList = j94Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        j94Var.T();
    }

    @Override
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}

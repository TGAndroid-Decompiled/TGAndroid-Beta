package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k74 extends o54 {
    public final TLRPC.StickerSet P1;
    public final p94 Q1;

    public k74(p94 p94Var, e eVar, Context context, h8c h8cVar, ArrayList arrayList, TLRPC.StickerSet stickerSet) {
        super(eVar, context, h8cVar, arrayList);
        this.Q1 = p94Var;
        this.P1 = stickerSet;
    }

    @Override
    public final void B0(boolean z) {
        p94 p94Var = this.Q1;
        ArrayList arrayList = p94Var.t1;
        TLRPC.StickerSet stickerSet = this.P1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(stickerSet.id))) {
                arrayList.add(Long.valueOf(stickerSet.id));
            }
        } else {
            arrayList.remove(Long.valueOf(stickerSet.id));
        }
        p94Var.T();
    }

    @Override
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}

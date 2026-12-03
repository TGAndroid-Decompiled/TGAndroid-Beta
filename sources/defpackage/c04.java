package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c04 extends kp {
    public final o04 c;

    public c04(o04 o04Var) {
        this.c = o04Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        o04 o04Var = this.c;
        l95 l95Var = o04Var.t1;
        a04 a04Var = o04Var.k1;
        tw twVar = o04Var.m1;
        if (twVar.getAdapter() != null && twVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = a04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (a04Var.c.length > 1) {
                    size = Math.min(l95Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = a04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) a04Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return l95Var.J;
    }
}

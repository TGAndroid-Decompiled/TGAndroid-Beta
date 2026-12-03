package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d04 extends lp {
    public final p04 c;

    public d04(p04 p04Var) {
        this.c = p04Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        p04 p04Var = this.c;
        n95 n95Var = p04Var.t1;
        b04 b04Var = p04Var.k1;
        uw uwVar = p04Var.m1;
        if (uwVar.getAdapter() != null && uwVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = b04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (b04Var.c.length > 1) {
                    size = Math.min(n95Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = b04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) b04Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return n95Var.J;
    }
}

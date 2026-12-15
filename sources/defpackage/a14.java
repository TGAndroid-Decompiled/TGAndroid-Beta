package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a14 extends yp {
    public final m14 c;

    public a14(m14 m14Var) {
        this.c = m14Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        m14 m14Var = this.c;
        bc5 bc5Var = m14Var.t1;
        y04 y04Var = m14Var.k1;
        ex exVar = m14Var.m1;
        if (exVar.getAdapter() != null && exVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = y04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (y04Var.c.length > 1) {
                    size = Math.min(bc5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = y04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) y04Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return bc5Var.J;
    }
}

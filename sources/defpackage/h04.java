package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h04 extends qp {
    public final t04 c;

    public h04(t04 t04Var) {
        this.c = t04Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        t04 t04Var = this.c;
        ba5 ba5Var = t04Var.t1;
        f04 f04Var = t04Var.k1;
        zw zwVar = t04Var.m1;
        if (zwVar.getAdapter() != null && zwVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = f04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (f04Var.c.length > 1) {
                    size = Math.min(ba5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = f04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) f04Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return ba5Var.J;
    }
}

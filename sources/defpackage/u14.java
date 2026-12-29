package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u14 extends kq {
    public final f24 c;

    public u14(f24 f24Var) {
        this.c = f24Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        f24 f24Var = this.c;
        pd5 pd5Var = f24Var.w1;
        t14 t14Var = f24Var.n1;
        qx qxVar = f24Var.p1;
        if (qxVar.getAdapter() != null && qxVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = t14Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (t14Var.c.length > 1) {
                    size = Math.min(pd5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = t14Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t14Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return pd5Var.J;
    }
}

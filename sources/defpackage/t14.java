package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t14 extends kq {
    public final e24 c;

    public t14(e24 e24Var) {
        this.c = e24Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        e24 e24Var = this.c;
        nd5 nd5Var = e24Var.w1;
        s14 s14Var = e24Var.n1;
        qx qxVar = e24Var.p1;
        if (qxVar.getAdapter() != null && qxVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = s14Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (s14Var.c.length > 1) {
                    size = Math.min(nd5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = s14Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) s14Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return nd5Var.J;
    }
}

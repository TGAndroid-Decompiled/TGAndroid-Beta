package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ez3 extends yp {
    public final qz3 c;

    public ez3(qz3 qz3Var) {
        this.c = qz3Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        qz3 qz3Var = this.c;
        m75 m75Var = qz3Var.x1;
        cz3 cz3Var = qz3Var.o1;
        hx hxVar = qz3Var.q1;
        if (hxVar.getAdapter() != null && hxVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = cz3Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (cz3Var.c.length > 1) {
                    size = Math.min(m75Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = cz3Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) cz3Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return m75Var.J;
    }
}

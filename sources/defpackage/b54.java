package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class b54 extends zq {
    public final m54 c;

    public b54(m54 m54Var) {
        this.c = m54Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        m54 m54Var = this.c;
        wh5 wh5Var = m54Var.w1;
        z44 z44Var = m54Var.n1;
        hy hyVar = m54Var.p1;
        if (hyVar.getAdapter() != null && hyVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = z44Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (z44Var.c.length > 1) {
                    size = Math.min(wh5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = z44Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) z44Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return wh5Var.J;
    }
}

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class m04 extends xp {
    public final y04 c;

    public m04(y04 y04Var) {
        this.c = y04Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        y04 y04Var = this.c;
        gb5 gb5Var = y04Var.t1;
        k04 k04Var = y04Var.k1;
        ex exVar = y04Var.m1;
        if (exVar.getAdapter() != null && exVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = k04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (k04Var.c.length > 1) {
                    size = Math.min(gb5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = k04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) k04Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return gb5Var.J;
    }
}

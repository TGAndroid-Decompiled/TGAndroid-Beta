package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k04 extends xp {
    public final w04 c;

    public k04(w04 w04Var) {
        this.c = w04Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        w04 w04Var = this.c;
        gb5 gb5Var = w04Var.t1;
        i04 i04Var = w04Var.k1;
        dx dxVar = w04Var.m1;
        if (dxVar.getAdapter() != null && dxVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = i04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (i04Var.c.length > 1) {
                    size = Math.min(gb5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = i04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) i04Var.b.get(i2);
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

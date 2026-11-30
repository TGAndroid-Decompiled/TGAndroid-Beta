package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ly3 extends yo {
    public final xy3 c;

    public ly3(xy3 xy3Var) {
        this.c = xy3Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        xy3 xy3Var = this.c;
        u75 u75Var = xy3Var.x1;
        jy3 jy3Var = xy3Var.o1;
        hw hwVar = xy3Var.q1;
        if (hwVar.getAdapter() != null && hwVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = jy3Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (jy3Var.c.length > 1) {
                    size = Math.min(u75Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = jy3Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) jy3Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return u75Var.J;
    }
}

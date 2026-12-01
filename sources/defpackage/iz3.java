package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iz3 extends xo {
    public final uz3 c;

    public iz3(uz3 uz3Var) {
        this.c = uz3Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        uz3 uz3Var = this.c;
        s85 s85Var = uz3Var.t1;
        gz3 gz3Var = uz3Var.k1;
        gw gwVar = uz3Var.m1;
        if (gwVar.getAdapter() != null && gwVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = gz3Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (gz3Var.c.length > 1) {
                    size = Math.min(s85Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = gz3Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) gz3Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return s85Var.J;
    }
}

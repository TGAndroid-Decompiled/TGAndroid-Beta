package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d54 extends zq {
    public final o54 c;

    public d54(o54 o54Var) {
        this.c = o54Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        o54 o54Var = this.c;
        ai5 ai5Var = o54Var.w1;
        b54 b54Var = o54Var.n1;
        hy hyVar = o54Var.p1;
        if (hyVar.getAdapter() != null && hyVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = b54Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (b54Var.c.length > 1) {
                    size = Math.min(ai5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = b54Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) b54Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return ai5Var.J;
    }
}

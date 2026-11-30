package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iy3 extends yo {
    public final uy3 c;

    public iy3(uy3 uy3Var) {
        this.c = uy3Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        uy3 uy3Var = this.c;
        r65 r65Var = uy3Var.x1;
        gy3 gy3Var = uy3Var.o1;
        hw hwVar = uy3Var.q1;
        if (hwVar.getAdapter() != null && hwVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = gy3Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (gy3Var.c.length > 1) {
                    size = Math.min(r65Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = gy3Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) gy3Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return r65Var.J;
    }
}

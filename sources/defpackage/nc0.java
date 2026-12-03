package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nc0 implements Runnable {
    public final h72 a;

    public nc0(h72 h72Var) {
        this.a = h72Var;
    }

    @Override
    public final void run() {
        vl vlVar;
        h72 h72Var = this.a;
        pl.f3(h72Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = h72Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && h72Var.x == 1.0f) {
            if (h72Var.y || ((vlVar = h72Var.b.k) != null && vlVar.C())) {
                int i = h72Var.w + 1;
                h72Var.w = i;
                h72Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    h72Var.w = 0;
                }
                if (h72Var.s > 6) {
                    h72Var.s = 0;
                }
                em emVar = new em(4, h72Var.r, tL_emojiList.document_id.get(h72Var.w).longValue());
                h72Var.a = emVar;
                h72Var.d.setAnimatedEmojiDrawable(emVar);
                int[] iArr = mc0.d0[h72Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                z45 z45Var = new z45();
                h72Var.f = z45Var;
                z45Var.d(i2, i3, i4, i5);
                h72Var.x = 0.0f;
                h72Var.b();
                h72Var.invalidate();
            }
        }
    }
}

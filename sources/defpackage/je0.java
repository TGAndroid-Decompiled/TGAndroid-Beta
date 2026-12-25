package defpackage;

import org.telegram.tgnet.TLRPC;
public final class je0 implements Runnable {
    public final k92 a;

    public je0(k92 k92Var) {
        this.a = k92Var;
    }

    @Override
    public final void run() {
        in inVar;
        k92 k92Var = this.a;
        cn.h3(k92Var.H, 1000L);
        TLRPC.TL_emojiList tL_emojiList = k92Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && k92Var.x == 1.0f) {
            if (k92Var.y || ((inVar = k92Var.b.k) != null && inVar.B())) {
                int i = k92Var.w + 1;
                k92Var.w = i;
                k92Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    k92Var.w = 0;
                }
                if (k92Var.s > 6) {
                    k92Var.s = 0;
                }
                rn rnVar = new rn(4, k92Var.r, tL_emojiList.document_id.get(k92Var.w).longValue());
                k92Var.a = rnVar;
                k92Var.d.setAnimatedEmojiDrawable(rnVar);
                int[] iArr = ie0.i0[k92Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                gd5 gd5Var = new gd5();
                k92Var.f = gd5Var;
                gd5Var.d(i2, i3, i4, i5);
                k92Var.x = 0.0f;
                k92Var.b();
                k92Var.invalidate();
            }
        }
    }
}

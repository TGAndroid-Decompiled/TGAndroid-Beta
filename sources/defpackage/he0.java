package defpackage;

import org.telegram.tgnet.TLRPC;
public final class he0 implements Runnable {
    public final f92 a;

    public he0(f92 f92Var) {
        this.a = f92Var;
    }

    @Override
    public final void run() {
        gn gnVar;
        f92 f92Var = this.a;
        an.i3(f92Var.H, 1000L);
        TLRPC.TL_emojiList tL_emojiList = f92Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && f92Var.x == 1.0f) {
            if (f92Var.y || ((gnVar = f92Var.b.k) != null && gnVar.B())) {
                int i = f92Var.w + 1;
                f92Var.w = i;
                f92Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    f92Var.w = 0;
                }
                if (f92Var.s > 6) {
                    f92Var.s = 0;
                }
                pn pnVar = new pn(4, f92Var.r, tL_emojiList.document_id.get(f92Var.w).longValue());
                f92Var.a = pnVar;
                f92Var.d.setAnimatedEmojiDrawable(pnVar);
                int[] iArr = ge0.i0[f92Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                dd5 dd5Var = new dd5();
                f92Var.f = dd5Var;
                dd5Var.d(i2, i3, i4, i5);
                f92Var.x = 0.0f;
                f92Var.b();
                f92Var.invalidate();
            }
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sc0 implements Runnable {
    public final l72 a;

    public sc0(l72 l72Var) {
        this.a = l72Var;
    }

    @Override
    public final void run() {
        am amVar;
        l72 l72Var = this.a;
        ul.f3(l72Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = l72Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && l72Var.x == 1.0f) {
            if (l72Var.y || ((amVar = l72Var.b.k) != null && amVar.C())) {
                int i = l72Var.w + 1;
                l72Var.w = i;
                l72Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    l72Var.w = 0;
                }
                if (l72Var.s > 6) {
                    l72Var.s = 0;
                }
                jm jmVar = new jm(4, l72Var.r, tL_emojiList.document_id.get(l72Var.w).longValue());
                l72Var.a = jmVar;
                l72Var.d.setAnimatedEmojiDrawable(jmVar);
                int[] iArr = rc0.d0[l72Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                n55 n55Var = new n55();
                l72Var.f = n55Var;
                n55Var.d(i2, i3, i4, i5);
                l72Var.x = 0.0f;
                l72Var.b();
                l72Var.invalidate();
            }
        }
    }
}

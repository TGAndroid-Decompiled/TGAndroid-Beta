package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pb0 implements Runnable {
    public final a62 a;

    public pb0(a62 a62Var) {
        this.a = a62Var;
    }

    @Override
    public final void run() {
        nl nlVar;
        a62 a62Var = this.a;
        hl.e3(a62Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = a62Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && a62Var.x == 1.0f) {
            if (a62Var.y || ((nlVar = a62Var.b.k) != null && nlVar.C())) {
                int i = a62Var.w + 1;
                a62Var.w = i;
                a62Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    a62Var.w = 0;
                }
                if (a62Var.s > 6) {
                    a62Var.s = 0;
                }
                wl wlVar = new wl(4, a62Var.r, tL_emojiList.document_id.get(a62Var.w).longValue());
                a62Var.a = wlVar;
                a62Var.d.setAnimatedEmojiDrawable(wlVar);
                int[] iArr = ob0.d0[a62Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                g35 g35Var = new g35();
                a62Var.f = g35Var;
                g35Var.d(i2, i3, i4, i5);
                a62Var.x = 0.0f;
                a62Var.b();
                a62Var.invalidate();
            }
        }
    }
}

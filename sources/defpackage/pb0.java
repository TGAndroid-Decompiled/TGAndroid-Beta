package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pb0 implements Runnable {
    public final z52 a;

    public pb0(z52 z52Var) {
        this.a = z52Var;
    }

    @Override
    public final void run() {
        ml mlVar;
        z52 z52Var = this.a;
        gl.e3(z52Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = z52Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && z52Var.x == 1.0f) {
            if (z52Var.y || ((mlVar = z52Var.b.k) != null && mlVar.C())) {
                int i = z52Var.w + 1;
                z52Var.w = i;
                z52Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    z52Var.w = 0;
                }
                if (z52Var.s > 6) {
                    z52Var.s = 0;
                }
                vl vlVar = new vl(4, z52Var.r, tL_emojiList.document_id.get(z52Var.w).longValue());
                z52Var.a = vlVar;
                z52Var.d.setAnimatedEmojiDrawable(vlVar);
                int[] iArr = ob0.d0[z52Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                l25 l25Var = new l25();
                z52Var.f = l25Var;
                l25Var.d(i2, i3, i4, i5);
                z52Var.x = 0.0f;
                z52Var.b();
                z52Var.invalidate();
            }
        }
    }
}

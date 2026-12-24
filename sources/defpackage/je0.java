package defpackage;

import org.telegram.tgnet.TLRPC;
public final class je0 implements Runnable {
    public final m92 a;

    public je0(m92 m92Var) {
        this.a = m92Var;
    }

    @Override
    public final void run() {
        in inVar;
        m92 m92Var = this.a;
        cn.h3(m92Var.H, 1000L);
        TLRPC.TL_emojiList tL_emojiList = m92Var.n;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty() && m92Var.x == 1.0f) {
            if (m92Var.y || ((inVar = m92Var.b.k) != null && inVar.B())) {
                int i = m92Var.w + 1;
                m92Var.w = i;
                m92Var.s++;
                if (i > tL_emojiList.document_id.size() - 1) {
                    m92Var.w = 0;
                }
                if (m92Var.s > 6) {
                    m92Var.s = 0;
                }
                rn rnVar = new rn(4, m92Var.r, tL_emojiList.document_id.get(m92Var.w).longValue());
                m92Var.a = rnVar;
                m92Var.d.setAnimatedEmojiDrawable(rnVar);
                int[] iArr = ie0.i0[m92Var.s];
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                int i5 = iArr[3];
                jd5 jd5Var = new jd5();
                m92Var.f = jd5Var;
                jd5Var.d(i2, i3, i4, i5);
                m92Var.x = 0.0f;
                m92Var.b();
                m92Var.invalidate();
            }
        }
    }
}

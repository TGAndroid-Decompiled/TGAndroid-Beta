package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ub2 extends LinearLayout implements as7 {
    public af0 a;
    public ze6 b;
    public int c;

    public final void a() {
        boolean z;
        af0 af0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = hw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = hw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            af0Var.o(dr5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        hw6 d0 = hw6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        af0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        es7.f(this.c).b(this, es7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.c).n(this, es7.y0);
    }
}

package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class dc2 extends LinearLayout implements nu7 {
    public lf0 a;
    public tg6 b;
    public int c;

    public final void a() {
        boolean z;
        lf0 lf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = rx6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = rx6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            lf0Var.o(vs5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        rx6 d0 = rx6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        lf0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ru7.f(this.c).b(this, ru7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.c).n(this, ru7.A0);
    }
}

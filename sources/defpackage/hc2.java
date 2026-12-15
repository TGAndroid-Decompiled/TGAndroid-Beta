package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class hc2 extends LinearLayout implements qv7 {
    public mf0 a;
    public uh6 b;
    public int c;

    public final void a() {
        boolean z;
        mf0 mf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = sy6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = sy6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            mf0Var.o(vt5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        sy6 d0 = sy6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        mf0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        uv7.f(this.c).b(this, uv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.c).n(this, uv7.A0);
    }
}

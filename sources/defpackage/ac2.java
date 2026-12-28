package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ac2 extends LinearLayout implements uv7 {
    public cg0 a;
    public uh6 b;
    public int c;

    public final void a() {
        boolean z;
        cg0 cg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = sy6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = sy6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            cg0Var.o(yt5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        sy6 e0 = sy6.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
        cg0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        yv7.f(this.c).b(this, yv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.c).n(this, yv7.A0);
    }
}

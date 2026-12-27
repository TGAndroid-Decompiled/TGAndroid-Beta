package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ee2 extends LinearLayout implements a38 {
    public vg0 a;
    public ao6 b;
    public int c;

    public final void a() {
        boolean z;
        vg0 vg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = q57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = q57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            vg0Var.o(oz5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        q57 e0 = q57.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
        vg0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        e38.f(this.c).b(this, e38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.c).n(this, e38.A0);
    }
}

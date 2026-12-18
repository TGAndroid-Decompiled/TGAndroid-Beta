package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class kd2 extends LinearLayout implements r18 {
    public xf0 a;
    public ym6 b;
    public int c;

    public final void a() {
        boolean z;
        xf0 xf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = l47.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = l47.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            xf0Var.o(qy5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        l47 d0 = l47.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
        xf0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        v18.f(this.c).b(this, v18.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.c).n(this, v18.A0);
    }
}

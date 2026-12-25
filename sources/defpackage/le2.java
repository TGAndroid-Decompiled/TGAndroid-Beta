package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class le2 extends LinearLayout implements r28 {
    public yg0 a;
    public eo6 b;
    public int c;

    public final void a() {
        boolean z;
        yg0 yg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = i57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = i57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            yg0Var.o(tz5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        i57 e0 = i57.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
        yg0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        v28.f(this.c).b(this, v28.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.c).n(this, v28.A0);
    }
}

package defpackage;

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class bc2 extends LinearLayout implements ax7 {
    public cg0 a;
    public yh6 b;
    public int c;

    public final void a() {
        boolean z;
        cg0 cg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = zz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = zz6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            cg0Var.o(au5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
            return;
        }
        zz6 e0 = zz6.e0(i);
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
        if (i == ex7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ex7.f(this.c).b(this, ex7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.c).n(this, ex7.A0);
    }
}

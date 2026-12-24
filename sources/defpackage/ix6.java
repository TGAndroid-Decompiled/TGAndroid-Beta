package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class ix6 extends LinearLayout implements f38 {
    public final yg0 a;
    public final int b;

    public ix6(Context context) {
        super(context);
        this.b = hwc.w0;
        setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        addView(yg0Var, mgf.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet r0 = x57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = x57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(xz5.b(document), "104_104", "tgs", hw3.f(document, l8c.U6, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        x57 e0 = x57.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        j38.f(this.b).b(this, j38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.b).n(this, j38.A0);
    }
}

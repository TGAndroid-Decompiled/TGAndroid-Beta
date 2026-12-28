package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class sq6 extends LinearLayout implements uv7 {
    public final cg0 a;
    public final int b;

    public sq6(Context context) {
        super(context);
        this.b = b6f.w0;
        setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, nqh.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet r0 = sy6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = sy6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(yt5.b(document), "104_104", "tgs", at3.f(document, aje.U6, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        sy6 e0 = sy6.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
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
        yv7.f(this.b).b(this, yv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.b).n(this, yv7.A0);
    }
}

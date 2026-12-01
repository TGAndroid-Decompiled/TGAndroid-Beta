package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class cn6 extends LinearLayout implements jr7 {
    public final ne0 a;
    public final int b;

    public cn6(Context context) {
        super(context);
        this.b = bgc.t0;
        setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
        setOrientation(1);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, uxe.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = ov6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = ov6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(jq5.b(document), "104_104", "tgs", sq3.f(document, ctb.a7, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        ov6 d0 = ov6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        nr7.f(this.b).b(this, nr7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.b).n(this, nr7.y0);
    }
}

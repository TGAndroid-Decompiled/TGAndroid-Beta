package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class em6 extends LinearLayout implements hq7 {
    public final de0 a;
    public final int b;

    public em6(Context context) {
        super(context);
        this.b = wec.t0;
        setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
        setOrientation(1);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, rwe.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = qu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = qu6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(mp5.b(document), "104_104", "tgs", yp3.f(document, xrb.a7, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        qu6 d0 = qu6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        lq7.f(this.b).b(this, lq7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.b).n(this, lq7.y0);
    }
}

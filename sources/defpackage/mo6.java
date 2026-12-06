package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class mo6 extends LinearLayout implements ut7 {
    public final gf0 a;
    public final int b;

    public mo6(Context context) {
        super(context);
        this.b = uic.t0;
        setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
        setOrientation(1);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        addView(gf0Var, n0f.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = yw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = yw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(sr5.b(document), "104_104", "tgs", sr3.f(document, svb.a7, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        yw6 d0 = yw6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        yt7.f(this.b).b(this, yt7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.b).n(this, yt7.A0);
    }
}

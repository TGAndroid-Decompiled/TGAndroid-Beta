package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class hr6 extends LinearLayout implements tw7 {
    public final mf0 a;
    public final int b;

    public hr6(Context context) {
        super(context);
        this.b = znc.t0;
        setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, n6f.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet r0 = uz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = uz6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(gu5.b(document), "104_104", "tgs", os3.f(document, p0c.U6, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        uz6 e0 = uz6.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        xw7.f(this.b).b(this, xw7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.b).n(this, xw7.A0);
    }
}

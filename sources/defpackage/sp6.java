package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class sp6 extends LinearLayout implements nu7 {
    public final lf0 a;
    public final int b;

    public sp6(Context context) {
        super(context);
        this.b = djc.t0;
        setPadding(0, am.M(12.0f), 0, am.M(12.0f));
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, b1f.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = rx6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = rx6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(vs5.b(document), "104_104", "tgs", ur3.f(document, jwb.a7, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        rx6 d0 = rx6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ru7.f(this.b).b(this, ru7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.b).n(this, ru7.A0);
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class vl6 extends LinearLayout implements kp7 {
    public final df0 a;
    public final int b;

    public vl6(Context context) {
        super(context);
        this.b = aec.t0;
        setPadding(0, hm.L(12.0f), 0, hm.L(12.0f));
        setOrientation(1);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        addView(df0Var, dve.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = iu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = iu6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(ep5.b(document), "104_104", "tgs", sq3.f(document, brb.a7, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        iu6 d0 = iu6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        op7.f(this.b).b(this, op7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.b).n(this, op7.y0);
    }
}

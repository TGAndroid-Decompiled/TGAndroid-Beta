package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class un6 extends LinearLayout implements zr7 {
    public final af0 a;
    public final int b;

    public un6(Context context) {
        super(context);
        this.b = xgc.t0;
        setPadding(0, ol.M(12.0f), 0, ol.M(12.0f));
        setOrientation(1);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        addView(af0Var, sye.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = gw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = gw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(cr5.b(document), "104_104", "tgs", mr3.f(document, wtb.a7, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        gw6 d0 = gw6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ds7.f(this.b).b(this, ds7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.b).n(this, ds7.y0);
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class cx6 extends LinearLayout implements a38 {
    public final vg0 a;
    public final int b;

    public cx6(Context context) {
        super(context);
        this.b = mfe.w0;
        setPadding(0, an.M(12.0f), 0, an.M(12.0f));
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, tzg.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet r0 = q57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = q57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(oz5.b(document), "104_104", "tgs", bw3.f(document, ord.U6, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        q57 e0 = q57.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        e38.f(this.b).b(this, e38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.b).n(this, e38.A0);
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class go6 extends LinearLayout implements nt7 {
    public final bf0 a;
    public final int b;

    public go6(Context context) {
        super(context);
        this.b = nic.t0;
        setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
        setOrientation(1);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        addView(bf0Var, j0f.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = sw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = sw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(lr5.b(document), "104_104", "tgs", nr3.f(document, lvb.a7, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        sw6 d0 = sw6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        rt7.f(this.b).b(this, rt7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.b).n(this, rt7.A0);
    }
}

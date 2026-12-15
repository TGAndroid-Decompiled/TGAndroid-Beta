package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class mq6 extends LinearLayout implements kv7 {
    public final mf0 a;
    public final int b;

    public mq6(Context context) {
        super(context);
        this.b = wkc.t0;
        setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, x2f.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = my6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = my6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(qt5.b(document), "104_104", "tgs", is3.f(document, vxb.U6, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        my6 d0 = my6.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ov7.f(this.b).b(this, ov7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.b).n(this, ov7.A0);
    }
}

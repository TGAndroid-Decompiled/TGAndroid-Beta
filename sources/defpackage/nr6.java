package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class nr6 extends LinearLayout implements ax7 {
    public final cg0 a;
    public final int b;

    public nr6(Context context) {
        super(context);
        this.b = t9f.w0;
        setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, euh.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet r0 = zz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = zz6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(au5.b(document), "104_104", "tgs", bt3.f(document, yle.U6, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        zz6 e0 = zz6.e0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ex7.f(this.b).b(this, ex7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.b).n(this, ex7.A0);
    }
}

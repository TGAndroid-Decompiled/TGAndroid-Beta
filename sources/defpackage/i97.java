package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public interface i97 {
    void E(int i, int i2, CharSequence charSequence, boolean z);

    void I(String str);

    void k(TLRPC.BotInlineResult botInlineResult, boolean z, int i);

    Paint.FontMetricsInt r();

    void z(TLRPC.TL_document tL_document, String str, Object obj);
}

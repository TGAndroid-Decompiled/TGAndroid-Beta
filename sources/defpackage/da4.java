package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class da4 {
    public boolean a;
    public StaticLayout b;
    public StaticLayout c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;

    public final void a(yd2 yd2Var) {
        TLRPC.Message message;
        String str;
        int parentWidth;
        String str2;
        SpannableStringBuilder e = oib.e(new Object[0], 2131750830, false);
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User Z1 = pk7.u1(yd2Var.d6).Z1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                if (Z1 == null) {
                    str = "DELETED";
                } else {
                    str = Z1.first_name;
                }
                if (bm.S1()) {
                    parentWidth = bm.S0();
                } else {
                    parentWidth = yd2Var.getParentWidth();
                }
                int i = (int) (parentWidth * 0.4f);
                int ceil = (int) Math.ceil(p0c.R2.measureText(wi6.M0(2131750422, null).concat(" ")));
                if (str == null) {
                    str = "";
                }
                String str3 = (String) TextUtils.ellipsize(str.replace('\n', ' '), p0c.S2, i - ceil, TextUtils.TruncateAt.END);
                String M0 = wi6.M0(2131750418, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new vkc(bm.o()), indexOf, str3.length() + indexOf, 33);
                    str2 = spannableStringBuilder;
                } else {
                    str2 = format;
                }
                TextPaint textPaint = p0c.T2;
                int M = bm.M(10.0f);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str2, textPaint, bm.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str2, 0, str2.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = bm.M(4.0f);
                this.i = bm.M(12.0f);
                this.e = (int) xu2.f(this.h, 2.0f, bm.M(4.0f) + this.c.getHeight() + bm.M(2.0f) + this.b.getHeight() + bm.M(4.0f), this.e);
                this.d = yd2Var.getExtraTextX() + bm.M(20.0f) + bm.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = bm.M(4.0f);
        this.i = bm.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}

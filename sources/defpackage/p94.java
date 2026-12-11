package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class p94 {
    public boolean a;
    public StaticLayout b;
    public StaticLayout c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;

    public final void a(td2 td2Var) {
        TLRPC.Message message;
        String str;
        int parentWidth;
        String str2;
        SpannableStringBuilder e = cfb.e(new Object[0], 2131750833, false);
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User X1 = li7.s1(td2Var.c6).X1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                if (X1 == null) {
                    str = "DELETED";
                } else {
                    str = X1.first_name;
                }
                if (am.R1()) {
                    parentWidth = am.R0();
                } else {
                    parentWidth = td2Var.getParentWidth();
                }
                int i = (int) (parentWidth * 0.4f);
                int ceil = (int) Math.ceil(jwb.X2.measureText(jh6.M0(2131750463, null).concat(" ")));
                if (str == null) {
                    str = "";
                }
                String str3 = (String) TextUtils.ellipsize(str.replace('\n', ' '), jwb.Y2, i - ceil, TextUtils.TruncateAt.END);
                String M0 = jh6.M0(2131750459, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new dgc(am.o()), indexOf, str3.length() + indexOf, 33);
                    str2 = spannableStringBuilder;
                } else {
                    str2 = format;
                }
                TextPaint textPaint = jwb.Z2;
                int M = am.M(10.0f);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str2, textPaint, am.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str2, 0, str2.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = am.M(4.0f);
                this.i = am.M(12.0f);
                this.e = (int) ku2.g(this.h, 2.0f, am.M(4.0f) + this.c.getHeight() + am.M(2.0f) + this.b.getHeight() + am.M(4.0f), this.e);
                this.d = td2Var.getExtraTextX() + am.M(20.0f) + am.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = am.M(4.0f);
        this.i = am.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}

package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ua4 {
    public boolean a;
    public StaticLayout b;
    public StaticLayout c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;

    public final void a(od2 od2Var) {
        TLRPC.Message message;
        String str;
        int parentWidth;
        String str2;
        SpannableStringBuilder e = teb.e(new Object[0], 2131750797, false);
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                qzc b2 = gj7.w1(od2Var.g6).b2(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                if (b2 == null) {
                    str = "DELETED";
                } else {
                    str = b2.first_name;
                }
                if (nm.S1()) {
                    parentWidth = nm.S0();
                } else {
                    parentWidth = od2Var.getParentWidth();
                }
                int i = (int) (parentWidth * 0.4f);
                int ceil = (int) Math.ceil(aje.R2.measureText(ki6.M0(2131750388, null).concat(" ")));
                if (str == null) {
                    str = "";
                }
                String str3 = (String) TextUtils.ellipsize(str.replace('\n', ' '), aje.S2, i - ceil, TextUtils.TruncateAt.END);
                String M0 = ki6.M0(2131750384, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new a3f(nm.o()), indexOf, str3.length() + indexOf, 33);
                    str2 = spannableStringBuilder;
                } else {
                    str2 = format;
                }
                TextPaint textPaint = aje.T2;
                int M = nm.M(10.0f);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str2, textPaint, nm.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str2, 0, str2.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = nm.M(4.0f);
                this.i = nm.M(12.0f);
                this.e = (int) du2.i(this.h, 2.0f, nm.M(4.0f) + this.c.getHeight() + nm.M(2.0f) + this.b.getHeight() + nm.M(4.0f), this.e);
                this.d = od2Var.getExtraTextX() + nm.M(20.0f) + nm.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = nm.M(4.0f);
        this.i = nm.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}

package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class qe4 {
    public boolean a;
    public StaticLayout b;
    public StaticLayout c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;

    public final void a(eg2 eg2Var) {
        TLRPC.Message message;
        String str;
        int parentWidth;
        String str2;
        SpannableStringBuilder e = kqb.e(new Object[0], 2131750797, false);
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User a2 = pq7.v1(eg2Var.g6).a2(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                if (a2 == null) {
                    str = "DELETED";
                } else {
                    str = a2.first_name;
                }
                if (cn.S1()) {
                    parentWidth = cn.S0();
                } else {
                    parentWidth = eg2Var.getParentWidth();
                }
                int i = (int) (parentWidth * 0.4f);
                int ceil = (int) Math.ceil(l8c.R2.measureText(xo6.M0(2131750389, null).concat(" ")));
                if (str == null) {
                    str = "";
                }
                String str3 = (String) TextUtils.ellipsize(str.replace('\n', ' '), l8c.S2, i - ceil, TextUtils.TruncateAt.END);
                String M0 = xo6.M0(2131750385, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new etc(cn.o()), indexOf, str3.length() + indexOf, 33);
                    str2 = spannableStringBuilder;
                } else {
                    str2 = format;
                }
                TextPaint textPaint = l8c.T2;
                int M = cn.M(10.0f);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, M + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str2, textPaint, cn.M(10.0f) + ((int) (textPaint.measureText((CharSequence) str2, 0, str2.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = cn.M(4.0f);
                this.i = cn.M(12.0f);
                this.e = (int) ax2.i(this.h, 2.0f, cn.M(4.0f) + this.c.getHeight() + cn.M(2.0f) + this.b.getHeight() + cn.M(4.0f), this.e);
                this.d = eg2Var.getExtraTextX() + cn.M(20.0f) + cn.M(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = cn.M(4.0f);
        this.i = cn.M(12.0f);
        this.e = 0;
        this.d = 0;
    }
}

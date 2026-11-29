package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class k84 {
    public boolean a;
    public StaticLayout b;
    public StaticLayout c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;

    public final void a(bd2 bd2Var) {
        TLRPC.Message message;
        String str;
        int parentWidth;
        String str2;
        SpannableStringBuilder e = q9b.e(new Object[0], 2131750807, false);
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaStory) {
                TLRPC.User Y1 = ye7.t1(bd2Var.a6).Y1(Long.valueOf(((TLRPC.TL_messageMediaStory) messageMedia).user_id));
                if (Y1 == null) {
                    str = "DELETED";
                } else {
                    str = Y1.first_name;
                }
                if (hm.O1()) {
                    parentWidth = hm.P0();
                } else {
                    parentWidth = bd2Var.getParentWidth();
                }
                int i = (int) (parentWidth * 0.4f);
                int ceil = (int) Math.ceil(brb.X2.measureText(nd6.M0(2131750437, null).concat(" ")));
                if (str == null) {
                    str = "";
                }
                String str3 = (String) TextUtils.ellipsize(str.replace('\n', ' '), brb.Y2, i - ceil, TextUtils.TruncateAt.END);
                String M0 = nd6.M0(2131750433, null);
                int indexOf = M0.indexOf("%1$s");
                String format = String.format(M0, str3);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    spannableStringBuilder.setSpan(new bbc(hm.o()), indexOf, str3.length() + indexOf, 33);
                    str2 = spannableStringBuilder;
                } else {
                    str2 = format;
                }
                TextPaint textPaint = brb.Z2;
                int L = hm.L(10.0f);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.b = new StaticLayout(e, textPaint, L + ((int) (textPaint.measureText(e, 0, e.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.c = new StaticLayout(str2, textPaint, hm.L(10.0f) + ((int) (textPaint.measureText((CharSequence) str2, 0, str2.length()) + 1.0f)), alignment, 1.0f, 0.0f, false);
                this.e = 0;
                this.h = hm.L(4.0f);
                this.i = hm.L(12.0f);
                this.e = (int) ht2.i(this.h, 2.0f, hm.L(4.0f) + this.c.getHeight() + hm.L(2.0f) + this.b.getHeight() + hm.L(4.0f), this.e);
                this.d = bd2Var.getExtraTextX() + hm.L(20.0f) + hm.L(12.0f) + Math.max(this.b.getWidth(), this.c.getWidth());
                return;
            }
        }
        this.h = hm.L(4.0f);
        this.i = hm.L(12.0f);
        this.e = 0;
        this.d = 0;
    }
}

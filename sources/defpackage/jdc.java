package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;
public class jdc extends URLSpan {
    public final boolean a;
    public final urb b;
    public TLObject c;
    public String d;

    public jdc(String str, urb urbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = urbVar;
    }

    @Override
    public void onClick(View view) {
        String url = getURL();
        if (url.startsWith("@")) {
            y01.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
            return;
        }
        y01.u(view.getContext(), url);
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        boolean z;
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        urb urbVar = this.b;
        if (urbVar != null) {
            urbVar.a(textPaint);
        }
        if (i == color && !this.a) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public jdc(String str, int i) {
        this(str, (urb) null);
        this.a = true;
    }

    public jdc(String str) {
        this(str, (urb) null);
    }
}

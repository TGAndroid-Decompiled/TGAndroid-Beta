package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;
public class drc extends URLSpan {
    public final boolean a;
    public final a5c b;
    public TLObject c;
    public String d;

    public drc(String str, a5c a5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = a5cVar;
    }

    @Override
    public void onClick(View view) {
        String url = getURL();
        if (url.startsWith("@")) {
            l21.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
            return;
        }
        l21.u(view.getContext(), url);
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        boolean z;
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        a5c a5cVar = this.b;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        }
        if (i == color && !this.a) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public drc(String str, int i) {
        this(str, (a5c) null);
        this.a = true;
    }

    public drc(String str) {
        this(str, (a5c) null);
    }
}

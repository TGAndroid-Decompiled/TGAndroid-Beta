package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class dr9 {
    public final wl0 a;
    public final int b;
    public final gr9 c;

    public dr9(gr9 gr9Var, wl0 wl0Var, int i) {
        this.c = gr9Var;
        this.a = wl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && ur9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                gr9 gr9Var = this.c;
                tp9 tp9Var = gr9Var.S3;
                if (tp9Var != null) {
                    tp9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = ev9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                gr9Var.h3.O(false);
                tp9 tp9Var2 = gr9Var.S3;
                if (tp9Var2 != null) {
                    tp9Var2.h();
                }
                gr9Var.q3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            gr9 gr9Var = this.c;
            tp9 tp9Var = gr9Var.S3;
            if (tp9Var != null) {
                tp9Var.d();
            }
            d.buttons.remove(i);
            gr9Var.h3.O(false);
            tp9 tp9Var2 = gr9Var.S3;
            if (tp9Var2 != null) {
                tp9Var2.h();
            }
            gr9Var.q3.onContentChanged();
        }
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            return true;
        }
        return false;
    }

    public final TL_iv.pageBlockButtonRow d() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

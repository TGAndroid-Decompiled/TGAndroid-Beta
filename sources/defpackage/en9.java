package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class en9 {
    public final xk0 a;
    public final int b;
    public final hn9 c;

    public en9(hn9 hn9Var, xk0 xk0Var, int i) {
        this.c = hn9Var;
        this.a = xk0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && vn9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                hn9 hn9Var = this.c;
                ul9 ul9Var = hn9Var.R3;
                if (ul9Var != null) {
                    ul9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = fr9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                hn9Var.g3.O(false);
                ul9 ul9Var2 = hn9Var.R3;
                if (ul9Var2 != null) {
                    ul9Var2.h();
                }
                hn9Var.p3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            hn9 hn9Var = this.c;
            ul9 ul9Var = hn9Var.R3;
            if (ul9Var != null) {
                ul9Var.d();
            }
            d.buttons.remove(i);
            hn9Var.g3.O(false);
            ul9 ul9Var2 = hn9Var.R3;
            if (ul9Var2 != null) {
                ul9Var2.h();
            }
            hn9Var.p3.onContentChanged();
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
        xk0 xk0Var = this.a;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

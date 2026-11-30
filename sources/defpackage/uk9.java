package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uk9 {
    public final mk0 a;
    public final int b;
    public final xk9 c;

    public uk9(xk9 xk9Var, mk0 mk0Var, int i) {
        this.c = xk9Var;
        this.a = mk0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && ll9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                xk9 xk9Var = this.c;
                kj9 kj9Var = xk9Var.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = uo9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                xk9Var.g3.O(false);
                kj9 kj9Var2 = xk9Var.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                xk9Var.p3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            xk9 xk9Var = this.c;
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            d.buttons.remove(i);
            xk9Var.g3.O(false);
            kj9 kj9Var2 = xk9Var.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            xk9Var.p3.onContentChanged();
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
        mk0 mk0Var = this.a;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

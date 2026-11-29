package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class el9 {
    public final ml0 a;
    public final int b;
    public final hl9 c;

    public el9(hl9 hl9Var, ml0 ml0Var, int i) {
        this.c = hl9Var;
        this.a = ml0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && vl9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                hl9 hl9Var = this.c;
                uj9 uj9Var = hl9Var.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = ep9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                hl9Var.g3.O(false);
                uj9 uj9Var2 = hl9Var.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                hl9Var.p3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            hl9 hl9Var = this.c;
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            d.buttons.remove(i);
            hl9Var.g3.O(false);
            uj9 uj9Var2 = hl9Var.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            hl9Var.p3.onContentChanged();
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
        ml0 ml0Var = this.a;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

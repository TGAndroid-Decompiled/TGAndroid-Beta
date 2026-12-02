package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class vn9 {
    public final jl0 a;
    public final int b;
    public final yn9 c;

    public vn9(yn9 yn9Var, jl0 jl0Var, int i) {
        this.c = yn9Var;
        this.a = jl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && mo9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                yn9 yn9Var = this.c;
                lm9 lm9Var = yn9Var.R3;
                if (lm9Var != null) {
                    lm9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = wr9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                yn9Var.g3.O(false);
                lm9 lm9Var2 = yn9Var.R3;
                if (lm9Var2 != null) {
                    lm9Var2.h();
                }
                yn9Var.p3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            yn9 yn9Var = this.c;
            lm9 lm9Var = yn9Var.R3;
            if (lm9Var != null) {
                lm9Var.d();
            }
            d.buttons.remove(i);
            yn9Var.g3.O(false);
            lm9 lm9Var2 = yn9Var.R3;
            if (lm9Var2 != null) {
                lm9Var2.h();
            }
            yn9Var.p3.onContentChanged();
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
        jl0 jl0Var = this.a;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

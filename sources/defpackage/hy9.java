package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class hy9 {
    public final mm0 a;
    public final int b;
    public final ky9 c;

    public hy9(ky9 ky9Var, mm0 mm0Var, int i) {
        this.c = ky9Var;
        this.a = mm0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && yy9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                ky9 ky9Var = this.c;
                xw9 xw9Var = ky9Var.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = i2a.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                ky9Var.k3.O(false);
                xw9 xw9Var2 = ky9Var.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                ky9Var.t3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            ky9 ky9Var = this.c;
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            d.buttons.remove(i);
            ky9Var.k3.O(false);
            xw9 xw9Var2 = ky9Var.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            ky9Var.t3.onContentChanged();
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
        mm0 mm0Var = this.a;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

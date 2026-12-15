package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class gr9 {
    public final wl0 a;
    public final int b;
    public final jr9 c;

    public gr9(jr9 jr9Var, wl0 wl0Var, int i) {
        this.c = jr9Var;
        this.a = wl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && xr9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                jr9 jr9Var = this.c;
                xp9 xp9Var = jr9Var.S3;
                if (xp9Var != null) {
                    xp9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = hv9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                jr9Var.h3.O(false);
                xp9 xp9Var2 = jr9Var.S3;
                if (xp9Var2 != null) {
                    xp9Var2.h();
                }
                jr9Var.q3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            jr9 jr9Var = this.c;
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.d();
            }
            d.buttons.remove(i);
            jr9Var.h3.O(false);
            xp9 xp9Var2 = jr9Var.S3;
            if (xp9Var2 != null) {
                xp9Var2.h();
            }
            jr9Var.q3.onContentChanged();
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

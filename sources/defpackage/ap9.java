package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ap9 {
    public final kl0 a;
    public final int b;
    public final dp9 c;

    public ap9(dp9 dp9Var, kl0 kl0Var, int i) {
        this.c = dp9Var;
        this.a = kl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && rp9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                dp9 dp9Var = this.c;
                rn9 rn9Var = dp9Var.R3;
                if (rn9Var != null) {
                    rn9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = bt9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                dp9Var.g3.O(false);
                rn9 rn9Var2 = dp9Var.R3;
                if (rn9Var2 != null) {
                    rn9Var2.h();
                }
                dp9Var.p3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            dp9 dp9Var = this.c;
            rn9 rn9Var = dp9Var.R3;
            if (rn9Var != null) {
                rn9Var.d();
            }
            d.buttons.remove(i);
            dp9Var.g3.O(false);
            rn9 rn9Var2 = dp9Var.R3;
            if (rn9Var2 != null) {
                rn9Var2.h();
            }
            dp9Var.p3.onContentChanged();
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
        kl0 kl0Var = this.a;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

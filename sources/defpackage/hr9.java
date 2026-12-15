package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class hr9 {
    public final wl0 a;
    public final int b;
    public final kr9 c;

    public hr9(kr9 kr9Var, wl0 wl0Var, int i) {
        this.c = kr9Var;
        this.a = wl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && yr9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                kr9 kr9Var = this.c;
                yp9 yp9Var = kr9Var.S3;
                if (yp9Var != null) {
                    yp9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = iv9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                kr9Var.h3.O(false);
                yp9 yp9Var2 = kr9Var.S3;
                if (yp9Var2 != null) {
                    yp9Var2.h();
                }
                kr9Var.q3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            kr9 kr9Var = this.c;
            yp9 yp9Var = kr9Var.S3;
            if (yp9Var != null) {
                yp9Var.d();
            }
            d.buttons.remove(i);
            kr9Var.h3.O(false);
            yp9 yp9Var2 = kr9Var.S3;
            if (yp9Var2 != null) {
                yp9Var2.h();
            }
            kr9Var.q3.onContentChanged();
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

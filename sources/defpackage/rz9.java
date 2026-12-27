package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class rz9 {
    public final jn0 a;
    public final int b;
    public final uz9 c;

    public rz9(uz9 uz9Var, jn0 jn0Var, int i) {
        this.c = uz9Var;
        this.a = jn0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && i0a.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                uz9 uz9Var = this.c;
                iy9 iy9Var = uz9Var.U3;
                if (iy9Var != null) {
                    iy9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = r3a.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                uz9Var.j3.O(false);
                iy9 iy9Var2 = uz9Var.U3;
                if (iy9Var2 != null) {
                    iy9Var2.h();
                }
                uz9Var.s3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            uz9 uz9Var = this.c;
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            d.buttons.remove(i);
            uz9Var.j3.O(false);
            iy9 iy9Var2 = uz9Var.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            uz9Var.s3.onContentChanged();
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
        jn0 jn0Var = this.a;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

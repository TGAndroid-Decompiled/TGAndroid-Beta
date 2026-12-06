package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class lp9 {
    public final ql0 a;
    public final int b;
    public final op9 c;

    public lp9(op9 op9Var, ql0 ql0Var, int i) {
        this.c = op9Var;
        this.a = ql0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && cq9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                op9 op9Var = this.c;
                co9 co9Var = op9Var.S3;
                if (co9Var != null) {
                    co9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = mt9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                op9Var.h3.O(false);
                co9 co9Var2 = op9Var.S3;
                if (co9Var2 != null) {
                    co9Var2.h();
                }
                op9Var.q3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            op9 op9Var = this.c;
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.d();
            }
            d.buttons.remove(i);
            op9Var.h3.O(false);
            co9 co9Var2 = op9Var.S3;
            if (co9Var2 != null) {
                co9Var2.h();
            }
            op9Var.q3.onContentChanged();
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
        ql0 ql0Var = this.a;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class et9 {
    public final vl0 a;
    public final int b;
    public final ht9 c;

    public et9(ht9 ht9Var, vl0 vl0Var, int i) {
        this.c = ht9Var;
        this.a = vl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && vt9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                ht9 ht9Var = this.c;
                wr9 wr9Var = ht9Var.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = fx9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                ht9Var.g3.O(false);
                wr9 wr9Var2 = ht9Var.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                ht9Var.p3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            ht9 ht9Var = this.c;
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            d.buttons.remove(i);
            ht9Var.g3.O(false);
            wr9 wr9Var2 = ht9Var.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            ht9Var.p3.onContentChanged();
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
        vl0 vl0Var = this.a;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cs9 {
    public final nm0 a;
    public final int b;
    public final fs9 c;

    public cs9(fs9 fs9Var, nm0 nm0Var, int i) {
        this.c = fs9Var;
        this.a = nm0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && ts9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                fs9 fs9Var = this.c;
                uq9 uq9Var = fs9Var.U3;
                if (uq9Var != null) {
                    uq9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = dw9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TLObject();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                fs9Var.j3.O(false);
                uq9 uq9Var2 = fs9Var.U3;
                if (uq9Var2 != null) {
                    uq9Var2.h();
                }
                fs9Var.s3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            fs9 fs9Var = this.c;
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            d.buttons.remove(i);
            fs9Var.j3.O(false);
            uq9 uq9Var2 = fs9Var.U3;
            if (uq9Var2 != null) {
                uq9Var2.h();
            }
            fs9Var.s3.onContentChanged();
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
        nm0 nm0Var = this.a;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}

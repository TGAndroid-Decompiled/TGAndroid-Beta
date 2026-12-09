package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class gq9 {
    public final vl0 a;
    public final int b;
    public final jq9 c;

    public gq9(jq9 jq9Var, vl0 vl0Var, int i) {
        this.c = jq9Var;
        this.a = vl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && xq9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                jq9 jq9Var = this.c;
                wo9 wo9Var = jq9Var.S3;
                if (wo9Var != null) {
                    wo9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = hu9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                jq9Var.h3.O(false);
                wo9 wo9Var2 = jq9Var.S3;
                if (wo9Var2 != null) {
                    wo9Var2.h();
                }
                jq9Var.q3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            jq9 jq9Var = this.c;
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.d();
            }
            d.buttons.remove(i);
            jq9Var.h3.O(false);
            wo9 wo9Var2 = jq9Var.S3;
            if (wo9Var2 != null) {
                wo9Var2.h();
            }
            jq9Var.q3.onContentChanged();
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

package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;
public final class ap9 implements ike {
    public final Layout a;
    public final int b;
    public final int c;
    public final cp9 d;

    public ap9(cp9 cp9Var, Layout layout, int i, int i2) {
        this.d = cp9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final Layout a() {
        return this.a;
    }

    @Override
    public final Rect c() {
        return null;
    }

    @Override
    public final CharSequence getPrefix() {
        return null;
    }

    @Override
    public final int getRow() {
        return 0;
    }

    @Override
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        yjc yjcVar;
        TL_iv.RichText richText;
        nm0 L0 = this.d.c.L0();
        if (L0 != null && (pageBlock = L0.b) != null && (yjcVar = pageBlock.caption) != null && (richText = yjcVar.text) != null) {
            return dw9.r(richText, null, true);
        }
        return "";
    }

    @Override
    public final int getX() {
        return this.b;
    }

    @Override
    public final int getY() {
        return this.c;
    }
}

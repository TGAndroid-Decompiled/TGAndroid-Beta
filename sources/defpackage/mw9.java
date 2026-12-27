package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;
public final class mw9 implements aqd {
    public final Layout a;
    public final int b;
    public final int c;
    public final ow9 d;

    public mw9(ow9 ow9Var, Layout layout, int i, int i2) {
        this.d = ow9Var;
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
        k6c k6cVar;
        TL_iv.RichText richText;
        jn0 c1 = this.d.c.c1();
        if (c1 != null && (pageBlock = c1.b) != null && (k6cVar = pageBlock.caption) != null && (richText = k6cVar.text) != null) {
            return r3a.r(richText, null, true);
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

package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;
public final class hn9 implements mhe {
    public final Layout a;
    public final int b;
    public final int c;
    public final jn9 d;

    public hn9(jn9 jn9Var, Layout layout, int i, int i2) {
        this.d = jn9Var;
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
        ghc ghcVar;
        TL_iv.RichText richText;
        nm0 J0 = this.d.c.J0();
        if (J0 != null && (pageBlock = J0.b) != null && (ghcVar = pageBlock.caption) != null && (richText = ghcVar.text) != null) {
            return ju9.r(richText, null, true);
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

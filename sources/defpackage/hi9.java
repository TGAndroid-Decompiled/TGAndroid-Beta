package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;
public final class hi9 implements mpb {
    public final Layout a;
    public final int b;
    public final int c;
    public final ji9 d;

    public hi9(ji9 ji9Var, Layout layout, int i, int i2) {
        this.d = ji9Var;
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
        ml0 ml0Var = this.d.f;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                return ep9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true);
            }
            return "";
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

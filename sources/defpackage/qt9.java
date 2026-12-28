package defpackage;

import android.graphics.Rect;
import android.text.Layout;
public final class qt9 implements mhe {
    public final Layout a;
    public final int b;
    public final int c;
    public final int d;
    public final qhc e;

    public qt9(Layout layout, int i, int i2, int i3, qhc qhcVar) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = qhcVar;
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
        return this.d;
    }

    @Override
    public final CharSequence getText() {
        return hee.h(this.e);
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

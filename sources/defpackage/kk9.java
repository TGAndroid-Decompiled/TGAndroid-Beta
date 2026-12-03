package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class kk9 implements isb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public kk9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                x7d x7dVar = (x7d) obj;
                y7d y7dVar = x7dVar.h;
                if (y7dVar == null) {
                    y7d y7dVar2 = new y7d(x7dVar);
                    x7dVar.h = y7dVar2;
                    return y7dVar2;
                }
                return y7dVar;
        }
    }

    @Override
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((wr9) this.c).X;
        }
    }

    @Override
    public final CharSequence getText() {
        switch (this.a) {
            case 0:
                StaticLayout staticLayout = (StaticLayout) this.b;
                if (staticLayout == null) {
                    return null;
                }
                return staticLayout.getText();
            default:
                Layout a = a();
                if (a == null) {
                    return null;
                }
                return a.getText();
        }
    }

    @Override
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                wr9 wr9Var = (wr9) this.c;
                return (wr9Var.V - wr9Var.m0) + ((x7d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((wr9) this.c).W + ((x7d) this.b).c;
        }
    }

    public kk9(wr9 wr9Var, x7d x7dVar) {
        this.c = wr9Var;
        this.b = x7dVar;
    }
}

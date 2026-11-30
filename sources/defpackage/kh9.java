package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class kh9 implements apb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public kh9(StaticLayout staticLayout, Rect rect) {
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
                c4d c4dVar = (c4d) obj;
                d4d d4dVar = c4dVar.h;
                if (d4dVar == null) {
                    d4d d4dVar2 = new d4d(c4dVar);
                    c4dVar.h = d4dVar2;
                    return d4dVar2;
                }
                return d4dVar;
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
                return ((vo9) this.c).V;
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
                vo9 vo9Var = (vo9) this.c;
                return (vo9Var.T - vo9Var.k0) + ((c4d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((vo9) this.c).U + ((c4d) this.b).c;
        }
    }

    public kh9(vo9 vo9Var, c4d c4dVar) {
        this.c = vo9Var;
        this.b = c4dVar;
    }
}

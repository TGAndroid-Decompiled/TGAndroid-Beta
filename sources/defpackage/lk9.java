package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class lk9 implements jsb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public lk9(StaticLayout staticLayout, Rect rect) {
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
                y7d y7dVar = (y7d) obj;
                z7d z7dVar = y7dVar.h;
                if (z7dVar == null) {
                    z7d z7dVar2 = new z7d(y7dVar);
                    y7dVar.h = z7dVar2;
                    return z7dVar2;
                }
                return z7dVar;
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
                return ((xr9) this.c).X;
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
                xr9 xr9Var = (xr9) this.c;
                return (xr9Var.V - xr9Var.m0) + ((y7d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((xr9) this.c).W + ((y7d) this.b).c;
        }
    }

    public lk9(xr9 xr9Var, y7d y7dVar) {
        this.c = xr9Var;
        this.b = y7dVar;
    }
}

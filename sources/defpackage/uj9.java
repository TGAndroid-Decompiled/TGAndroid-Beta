package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class uj9 implements orb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public uj9(StaticLayout staticLayout, Rect rect) {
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
                y6d y6dVar = (y6d) obj;
                z6d z6dVar = y6dVar.h;
                if (z6dVar == null) {
                    z6d z6dVar2 = new z6d(y6dVar);
                    y6dVar.h = z6dVar2;
                    return z6dVar2;
                }
                return z6dVar;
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
                return ((gr9) this.c).X;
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
                gr9 gr9Var = (gr9) this.c;
                return (gr9Var.V - gr9Var.m0) + ((y6d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((gr9) this.c).W + ((y6d) this.b).c;
        }
    }

    public uj9(gr9 gr9Var, y6d y6dVar) {
        this.c = gr9Var;
        this.b = y6dVar;
    }
}

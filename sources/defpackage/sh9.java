package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class sh9 implements mpb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public sh9(StaticLayout staticLayout, Rect rect) {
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
                n4d n4dVar = (n4d) obj;
                o4d o4dVar = n4dVar.h;
                if (o4dVar == null) {
                    o4d o4dVar2 = new o4d(n4dVar);
                    n4dVar.h = o4dVar2;
                    return o4dVar2;
                }
                return o4dVar;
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
                return ((fp9) this.c).V;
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
                fp9 fp9Var = (fp9) this.c;
                return (fp9Var.T - fp9Var.k0) + ((n4d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((fp9) this.c).U + ((n4d) this.b).c;
        }
    }

    public sh9(fp9 fp9Var, n4d n4dVar) {
        this.c = fp9Var;
        this.b = n4dVar;
    }
}

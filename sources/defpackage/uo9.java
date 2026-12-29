package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class uo9 implements ike {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public uo9(StaticLayout staticLayout, Rect rect) {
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
                t2g t2gVar = (t2g) obj;
                u2g u2gVar = t2gVar.h;
                if (u2gVar == null) {
                    u2g u2gVar2 = new u2g(t2gVar);
                    t2gVar.h = u2gVar2;
                    return u2gVar2;
                }
                return u2gVar;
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
                return ((ew9) this.c).a0;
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
                ew9 ew9Var = (ew9) this.c;
                return (ew9Var.Y - ew9Var.p0) + ((t2g) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((ew9) this.c).Z + ((t2g) this.b).c;
        }
    }

    public uo9(ew9 ew9Var, t2g t2gVar) {
        this.c = ew9Var;
        this.b = t2gVar;
    }
}

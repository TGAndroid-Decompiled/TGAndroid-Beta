package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class hj9 implements kte {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public hj9(StaticLayout staticLayout, Rect rect) {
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
                kag kagVar = (kag) obj;
                lag lagVar = kagVar.h;
                if (lagVar == null) {
                    lag lagVar2 = new lag(kagVar);
                    kagVar.h = lagVar2;
                    return lagVar2;
                }
                return lagVar;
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
                return ((fq9) this.c).a0;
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
                fq9 fq9Var = (fq9) this.c;
                return (fq9Var.Y - fq9Var.p0) + ((kag) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((fq9) this.c).Z + ((kag) this.b).c;
        }
    }

    public hj9(fq9 fq9Var, kag kagVar) {
        this.c = fq9Var;
        this.b = kagVar;
    }
}

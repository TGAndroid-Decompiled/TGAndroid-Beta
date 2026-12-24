package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class tp9 implements azb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public tp9(StaticLayout staticLayout, Rect rect) {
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
                ufd ufdVar = (ufd) obj;
                vfd vfdVar = ufdVar.h;
                if (vfdVar == null) {
                    vfd vfdVar2 = new vfd(ufdVar);
                    ufdVar.h = vfdVar2;
                    return vfdVar2;
                }
                return vfdVar;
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
                return ((hx9) this.c).X;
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
                hx9 hx9Var = (hx9) this.c;
                return (hx9Var.V - hx9Var.m0) + ((ufd) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((hx9) this.c).W + ((ufd) this.b).c;
        }
    }

    public tp9(hx9 hx9Var, ufd ufdVar) {
        this.c = hx9Var;
        this.b = ufdVar;
    }
}

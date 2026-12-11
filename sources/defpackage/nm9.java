package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class nm9 implements vub {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public nm9(StaticLayout staticLayout, Rect rect) {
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
                ead eadVar = (ead) obj;
                fad fadVar = eadVar.h;
                if (fadVar == null) {
                    fad fadVar2 = new fad(eadVar);
                    eadVar.h = fadVar2;
                    return fadVar2;
                }
                return fadVar;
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
                return ((au9) this.c).X;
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
                au9 au9Var = (au9) this.c;
                return (au9Var.V - au9Var.m0) + ((ead) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((au9) this.c).W + ((ead) this.b).c;
        }
    }

    public nm9(au9 au9Var, ead eadVar) {
        this.c = au9Var;
        this.b = eadVar;
    }
}

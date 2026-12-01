package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class vj9 implements qrb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public vj9(StaticLayout staticLayout, Rect rect) {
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
                z6d z6dVar = (z6d) obj;
                a7d a7dVar = z6dVar.h;
                if (a7dVar == null) {
                    a7d a7dVar2 = new a7d(z6dVar);
                    z6dVar.h = a7dVar2;
                    return a7dVar2;
                }
                return a7dVar;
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
                return ((hr9) this.c).X;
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
                hr9 hr9Var = (hr9) this.c;
                return (hr9Var.V - hr9Var.m0) + ((z6d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((hr9) this.c).W + ((z6d) this.b).c;
        }
    }

    public vj9(hr9 hr9Var, z6d z6dVar) {
        this.c = hr9Var;
        this.b = z6dVar;
    }
}

package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class rl9 implements wtb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public rl9(StaticLayout staticLayout, Rect rect) {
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
                n9d n9dVar = (n9d) obj;
                o9d o9dVar = n9dVar.h;
                if (o9dVar == null) {
                    o9d o9dVar2 = new o9d(n9dVar);
                    n9dVar.h = o9dVar2;
                    return o9dVar2;
                }
                return o9dVar;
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
                return ((ct9) this.c).X;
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
                ct9 ct9Var = (ct9) this.c;
                return (ct9Var.V - ct9Var.m0) + ((n9d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((ct9) this.c).W + ((n9d) this.b).c;
        }
    }

    public rl9(ct9 ct9Var, n9d n9dVar) {
        this.c = ct9Var;
        this.b = n9dVar;
    }
}

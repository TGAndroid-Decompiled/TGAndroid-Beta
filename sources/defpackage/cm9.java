package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class cm9 implements dub {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public cm9(StaticLayout staticLayout, Rect rect) {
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
                t9d t9dVar = (t9d) obj;
                u9d u9dVar = t9dVar.h;
                if (u9dVar == null) {
                    u9d u9dVar2 = new u9d(t9dVar);
                    t9dVar.h = u9dVar2;
                    return u9dVar2;
                }
                return u9dVar;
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
                return ((nt9) this.c).X;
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
                nt9 nt9Var = (nt9) this.c;
                return (nt9Var.V - nt9Var.m0) + ((t9d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((nt9) this.c).W + ((t9d) this.b).c;
        }
    }

    public cm9(nt9 nt9Var, t9d t9dVar) {
        this.c = nt9Var;
        this.b = t9dVar;
    }
}

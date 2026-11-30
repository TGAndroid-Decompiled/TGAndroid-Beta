package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class ri9 implements iqb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public ri9(StaticLayout staticLayout, Rect rect) {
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
                u5d u5dVar = (u5d) obj;
                v5d v5dVar = u5dVar.h;
                if (v5dVar == null) {
                    v5d v5dVar2 = new v5d(u5dVar);
                    u5dVar.h = v5dVar2;
                    return v5dVar2;
                }
                return v5dVar;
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
                return ((dq9) this.c).X;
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
                dq9 dq9Var = (dq9) this.c;
                return (dq9Var.V - dq9Var.m0) + ((u5d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((dq9) this.c).W + ((u5d) this.b).c;
        }
    }

    public ri9(dq9 dq9Var, u5d u5dVar) {
        this.c = dq9Var;
        this.b = u5dVar;
    }
}

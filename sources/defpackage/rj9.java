package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class rj9 implements lrb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public rj9(StaticLayout staticLayout, Rect rect) {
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
                v6d v6dVar = (v6d) obj;
                w6d w6dVar = v6dVar.h;
                if (w6dVar == null) {
                    w6d w6dVar2 = new w6d(v6dVar);
                    v6dVar.h = w6dVar2;
                    return w6dVar2;
                }
                return w6dVar;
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
                return ((dr9) this.c).X;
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
                dr9 dr9Var = (dr9) this.c;
                return (dr9Var.V - dr9Var.m0) + ((v6d) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((dr9) this.c).W + ((v6d) this.b).c;
        }
    }

    public rj9(dr9 dr9Var, v6d v6dVar) {
        this.c = dr9Var;
        this.b = v6dVar;
    }
}

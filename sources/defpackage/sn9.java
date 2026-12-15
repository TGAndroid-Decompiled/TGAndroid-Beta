package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class sn9 implements iwb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public sn9(StaticLayout staticLayout, Rect rect) {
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
                ybd ybdVar = (ybd) obj;
                zbd zbdVar = ybdVar.h;
                if (zbdVar == null) {
                    zbd zbdVar2 = new zbd(ybdVar);
                    ybdVar.h = zbdVar2;
                    return zbdVar2;
                }
                return zbdVar;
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
                return ((gv9) this.c).X;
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
                gv9 gv9Var = (gv9) this.c;
                return (gv9Var.V - gv9Var.m0) + ((ybd) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((gv9) this.c).W + ((ybd) this.b).c;
        }
    }

    public sn9(gv9 gv9Var, ybd ybdVar) {
        this.c = gv9Var;
        this.b = ybdVar;
    }
}

package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
public final class vn9 implements pwb {
    public final byte a = 0;
    public final Object b;
    public final Object c;

    public vn9(StaticLayout staticLayout, Rect rect) {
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
                hcd hcdVar = (hcd) obj;
                icd icdVar = hcdVar.h;
                if (icdVar == null) {
                    icd icdVar2 = new icd(hcdVar);
                    hcdVar.h = icdVar2;
                    return icdVar2;
                }
                return icdVar;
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
                return ((jv9) this.c).X;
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
                jv9 jv9Var = (jv9) this.c;
                return (jv9Var.V - jv9Var.m0) + ((hcd) this.b).b;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((jv9) this.c).W + ((hcd) this.b).c;
        }
    }

    public vn9(jv9 jv9Var, hcd hcdVar) {
        this.c = jv9Var;
        this.b = hcdVar;
    }
}

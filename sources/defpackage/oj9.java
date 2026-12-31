package defpackage;

import android.graphics.Rect;
import android.text.Layout;
public final class oj9 implements kte {
    public final byte a;
    public final Layout b;
    public final int c;
    public final int d;
    public final Object e;

    public oj9(Object obj, Layout layout, int i, int i2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = layout;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Layout a() {
        byte b = this.a;
        return this.b;
    }

    @Override
    public final Rect c() {
        byte b = this.a;
        return null;
    }

    @Override
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override
    public final int getRow() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final CharSequence getText() {
        wjc wjcVar;
        ylc ylcVar;
        urc urcVar;
        urc urcVar2;
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                hm0 W = ((pj9) ((gk4) obj).e).W();
                if (W == null || (wjcVar = W.b) == null || (ylcVar = wjcVar.caption) == null || (urcVar = ylcVar.text) == null) {
                    return "";
                }
                return eq9.r(urcVar, null, true);
            case 1:
                hm0 hm0Var = ((vj9) obj).f;
                if (hm0Var == null) {
                    return "";
                }
                wjc wjcVar2 = hm0Var.b;
                if (!(wjcVar2 instanceof mkc)) {
                    return "";
                }
                return eq9.r(((mkc) wjcVar2).title, null, true);
            default:
                hm0 hm0Var2 = ((tp9) obj).a;
                if (hm0Var2 == null) {
                    return "";
                }
                wjc wjcVar3 = hm0Var2.b;
                if (!(wjcVar3 instanceof slc) || (urcVar2 = ((slc) wjcVar3).title) == null) {
                    return "";
                }
                return eq9.r(urcVar2, null, true);
        }
    }

    @Override
    public final int getX() {
        switch (this.a) {
            case 0:
                return this.c;
            case 1:
                return this.c;
            default:
                return this.c;
        }
    }

    @Override
    public final int getY() {
        switch (this.a) {
            case 0:
                return this.d;
            case 1:
                return this.d;
            default:
                return this.d;
        }
    }
}

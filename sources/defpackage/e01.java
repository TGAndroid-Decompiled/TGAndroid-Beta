package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class e01 implements p01, fv3, tu2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public e01(gv3 gv3Var, int i, int i2, p82 p82Var) {
        this.a = (byte) 2;
        this.b = gv3Var;
        this.c = i;
        this.d = i2;
        this.e = p82Var;
    }

    @Override
    public final void a(String str) {
        gv3 gv3Var = (gv3) this.b;
        p82 p82Var = (p82) this.e;
        Editable text = gv3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof hn) && !(characterStyle instanceof f49)) {
                    int spanStart = text.getSpanStart(characterStyle);
                    int spanEnd = text.getSpanEnd(characterStyle);
                    text.removeSpan(characterStyle);
                    if (spanStart < i) {
                        text.setSpan(characterStyle, spanStart, i, 33);
                    }
                    if (spanEnd > i2) {
                        text.setSpan(characterStyle, i2, spanEnd, 33);
                    }
                }
            }
        }
        try {
            text.setSpan(gv3Var.B(str), i, i2, 33);
        } catch (Exception unused) {
        }
        ev3 ev3Var = gv3Var.U1;
        if (ev3Var != null) {
            ev3Var.c();
        }
        if (p82Var != null) {
            p82Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        p17 p17Var = (p17) this.b;
        Surface surface = (Surface) this.e;
        zi8 zi8Var = (zi8) obj;
        ((vz6) p17Var.a.get()).getClass();
        if (surface == null) {
            zi8Var.Q(null);
            p17Var.n = null;
            return;
        }
        n17 n17Var = new n17(surface, this.c, this.d);
        p17Var.n = n17Var;
        zi8Var.Q(n17Var);
    }

    @Override
    public final void b(o01 o01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                x01 x01Var = (x01) obj2;
                x01Var.a.j(new h01(x01Var, this.c, (n01) obj, this.d, o01Var, (byte) 1), 0L);
                return;
            default:
                x01 x01Var2 = (x01) obj2;
                x01Var2.a.j(new h01(x01Var2, this.c, (s01) obj, this.d, o01Var, (byte) 0), 0L);
                return;
        }
    }

    public e01(x01 x01Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = x01Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public e01(p17 p17Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = p17Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

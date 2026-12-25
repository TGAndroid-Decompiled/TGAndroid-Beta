package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class b21 implements m21, q04, ly2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public b21(r04 r04Var, int i, int i2, gb2 gb2Var) {
        this.a = (byte) 2;
        this.b = r04Var;
        this.c = i;
        this.d = i2;
        this.e = gb2Var;
    }

    @Override
    public final void a(String str) {
        r04 r04Var = (r04) this.b;
        gb2 gb2Var = (gb2) this.e;
        Editable text = r04Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof co) && !(characterStyle instanceof ki9)) {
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
            text.setSpan(r04Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        p04 p04Var = r04Var.X1;
        if (p04Var != null) {
            p04Var.u();
        }
        if (gb2Var != null) {
            gb2Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        nc7 nc7Var = (nc7) this.b;
        Surface surface = (Surface) this.e;
        pw8 pw8Var = (pw8) obj;
        ((ta7) nc7Var.a.get()).getClass();
        if (surface == null) {
            pw8Var.Q(null);
            nc7Var.n = null;
            return;
        }
        lc7 lc7Var = new lc7(surface, this.c, this.d);
        nc7Var.n = lc7Var;
        pw8Var.Q(lc7Var);
    }

    @Override
    public final void b(l21 l21Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                u21 u21Var = (u21) obj2;
                u21Var.a.j(new e21(u21Var, this.c, (k21) obj, this.d, l21Var, (byte) 1), 0L);
                return;
            default:
                u21 u21Var2 = (u21) obj2;
                u21Var2.a.j(new e21(u21Var2, this.c, (p21) obj, this.d, l21Var, (byte) 0), 0L);
                return;
        }
    }

    public b21(u21 u21Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = u21Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public b21(nc7 nc7Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = nc7Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class d21 implements o21, s04, ny2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public d21(t04 t04Var, int i, int i2, ib2 ib2Var) {
        this.a = (byte) 2;
        this.b = t04Var;
        this.c = i;
        this.d = i2;
        this.e = ib2Var;
    }

    @Override
    public final void a(String str) {
        t04 t04Var = (t04) this.b;
        ib2 ib2Var = (ib2) this.e;
        Editable text = t04Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof co) && !(characterStyle instanceof kj9)) {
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
            text.setSpan(t04Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        r04 r04Var = t04Var.X1;
        if (r04Var != null) {
            r04Var.u();
        }
        if (ib2Var != null) {
            ib2Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        cd7 cd7Var = (cd7) this.b;
        Surface surface = (Surface) this.e;
        px8 px8Var = (px8) obj;
        ((ib7) cd7Var.a.get()).getClass();
        if (surface == null) {
            px8Var.Q(null);
            cd7Var.n = null;
            return;
        }
        ad7 ad7Var = new ad7(surface, this.c, this.d);
        cd7Var.n = ad7Var;
        px8Var.Q(ad7Var);
    }

    @Override
    public final void b(n21 n21Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                w21 w21Var = (w21) obj2;
                w21Var.a.j(new g21(w21Var, this.c, (m21) obj, this.d, n21Var, (byte) 1), 0L);
                return;
            default:
                w21 w21Var2 = (w21) obj2;
                w21Var2.a.j(new g21(w21Var2, this.c, (r21) obj, this.d, n21Var, (byte) 0), 0L);
                return;
        }
    }

    public d21(w21 w21Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = w21Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public d21(cd7 cd7Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = cd7Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

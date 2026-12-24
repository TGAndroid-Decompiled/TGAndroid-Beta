package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class k01 implements v01, yw3, cw2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public k01(zw3 zw3Var, int i, int i2, d92 d92Var) {
        this.a = (byte) 2;
        this.b = zw3Var;
        this.c = i;
        this.d = i2;
        this.e = d92Var;
    }

    @Override
    public final void a(String str) {
        zw3 zw3Var = (zw3) this.b;
        d92 d92Var = (d92) this.e;
        Editable text = zw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof bn) && !(characterStyle instanceof qc9)) {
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
            text.setSpan(zw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        xw3 xw3Var = zw3Var.U1;
        if (xw3Var != null) {
            xw3Var.p();
        }
        if (d92Var != null) {
            d92Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        c77 c77Var = (c77) this.b;
        Surface surface = (Surface) this.e;
        br8 br8Var = (br8) obj;
        ((i57) c77Var.a.get()).getClass();
        if (surface == null) {
            br8Var.Q(null);
            c77Var.n = null;
            return;
        }
        a77 a77Var = new a77(surface, this.c, this.d);
        c77Var.n = a77Var;
        br8Var.Q(a77Var);
    }

    @Override
    public final void b(u01 u01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                d11 d11Var = (d11) obj2;
                d11Var.a.j(new n01(d11Var, this.c, (t01) obj, this.d, u01Var, (byte) 1), 0L);
                return;
            default:
                d11 d11Var2 = (d11) obj2;
                d11Var2.a.j(new n01(d11Var2, this.c, (y01) obj, this.d, u01Var, (byte) 0), 0L);
                return;
        }
    }

    public k01(d11 d11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = d11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public k01(c77 c77Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = c77Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

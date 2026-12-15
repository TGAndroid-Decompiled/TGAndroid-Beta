package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class n01 implements y01, uw3, ew2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public n01(vw3 vw3Var, int i, int i2, i92 i92Var) {
        this.a = (byte) 2;
        this.b = vw3Var;
        this.c = i;
        this.d = i2;
        this.e = i92Var;
    }

    @Override
    public final void a(String str) {
        vw3 vw3Var = (vw3) this.b;
        i92 i92Var = (i92) this.e;
        Editable text = vw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof bn) && !(characterStyle instanceof pa9)) {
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
            text.setSpan(vw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        tw3 tw3Var = vw3Var.U1;
        if (tw3Var != null) {
            tw3Var.e();
        }
        if (i92Var != null) {
            i92Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        t57 t57Var = (t57) this.b;
        Surface surface = (Surface) this.e;
        fp8 fp8Var = (fp8) obj;
        ((a47) t57Var.a.get()).getClass();
        if (surface == null) {
            fp8Var.Q(null);
            t57Var.n = null;
            return;
        }
        r57 r57Var = new r57(surface, this.c, this.d);
        t57Var.n = r57Var;
        fp8Var.Q(r57Var);
    }

    @Override
    public final void b(x01 x01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                g11 g11Var = (g11) obj2;
                g11Var.a.j(new q01(g11Var, this.c, (w01) obj, this.d, x01Var, (byte) 1), 0L);
                return;
            default:
                g11 g11Var2 = (g11) obj2;
                g11Var2.a.j(new q01(g11Var2, this.c, (b11) obj, this.d, x01Var, (byte) 0), 0L);
                return;
        }
    }

    public n01(g11 g11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = g11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public n01(t57 t57Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = t57Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

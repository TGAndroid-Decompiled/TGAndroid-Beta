package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class i01 implements t01, ew3, ov2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public i01(fw3 fw3Var, int i, int i2, g92 g92Var) {
        this.a = (byte) 2;
        this.b = fw3Var;
        this.c = i;
        this.d = i2;
        this.e = g92Var;
    }

    @Override
    public final void a(String str) {
        fw3 fw3Var = (fw3) this.b;
        g92 g92Var = (g92) this.e;
        Editable text = fw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof um) && !(characterStyle instanceof s89)) {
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
            text.setSpan(fw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        dw3 dw3Var = fw3Var.U1;
        if (dw3Var != null) {
            dw3Var.n();
        }
        if (g92Var != null) {
            g92Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        g47 g47Var = (g47) this.b;
        Surface surface = (Surface) this.e;
        in8 in8Var = (in8) obj;
        ((m27) g47Var.a.get()).getClass();
        if (surface == null) {
            in8Var.Q(null);
            g47Var.n = null;
            return;
        }
        e47 e47Var = new e47(surface, this.c, this.d);
        g47Var.n = e47Var;
        in8Var.Q(e47Var);
    }

    @Override
    public final void b(s01 s01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                b11 b11Var = (b11) obj2;
                b11Var.a.j(new l01(b11Var, this.c, (r01) obj, this.d, s01Var, (byte) 1), 0L);
                return;
            default:
                b11 b11Var2 = (b11) obj2;
                b11Var2.a.j(new l01(b11Var2, this.c, (w01) obj, this.d, s01Var, (byte) 0), 0L);
                return;
        }
    }

    public i01(b11 b11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = b11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public i01(g47 g47Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = g47Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

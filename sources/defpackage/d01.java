package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class d01 implements o01, zv3, lv2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public d01(aw3 aw3Var, int i, int i2, c92 c92Var) {
        this.a = (byte) 2;
        this.b = aw3Var;
        this.c = i;
        this.d = i2;
        this.e = c92Var;
    }

    @Override
    public final void a(String str) {
        aw3 aw3Var = (aw3) this.b;
        c92 c92Var = (c92) this.e;
        Editable text = aw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof pm) && !(characterStyle instanceof a79)) {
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
            text.setSpan(aw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        yv3 yv3Var = aw3Var.U1;
        if (yv3Var != null) {
            yv3Var.o();
        }
        if (c92Var != null) {
            c92Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        q37 q37Var = (q37) this.b;
        Surface surface = (Surface) this.e;
        ul8 ul8Var = (ul8) obj;
        ((w17) q37Var.a.get()).getClass();
        if (surface == null) {
            ul8Var.Q(null);
            q37Var.n = null;
            return;
        }
        o37 o37Var = new o37(surface, this.c, this.d);
        q37Var.n = o37Var;
        ul8Var.Q(o37Var);
    }

    @Override
    public final void b(n01 n01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                w01 w01Var = (w01) obj2;
                w01Var.a.j(new g01(w01Var, this.c, (m01) obj, this.d, n01Var, (byte) 1), 0L);
                return;
            default:
                w01 w01Var2 = (w01) obj2;
                w01Var2.a.j(new g01(w01Var2, this.c, (r01) obj, this.d, n01Var, (byte) 0), 0L);
                return;
        }
    }

    public d01(w01 w01Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = w01Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public d01(q37 q37Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = q37Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

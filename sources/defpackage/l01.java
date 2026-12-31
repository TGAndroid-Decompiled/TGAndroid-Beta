package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class l01 implements w01, wv3, zt2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public l01(xv3 xv3Var, int i, int i2, v72 v72Var) {
        this.a = (byte) 2;
        this.b = xv3Var;
        this.c = i;
        this.d = i2;
        this.e = v72Var;
    }

    @Override
    public final void a(String str) {
        xv3 xv3Var = (xv3) this.b;
        v72 v72Var = (v72) this.e;
        Editable text = xv3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof pn) && !(characterStyle instanceof p69)) {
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
            text.setSpan(xv3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        vv3 vv3Var = xv3Var.X1;
        if (vv3Var != null) {
            vv3Var.l();
        }
        if (v72Var != null) {
            v72Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        i37 i37Var = (i37) this.b;
        Surface surface = (Surface) this.e;
        yl8 yl8Var = (yl8) obj;
        ((n17) i37Var.a.get()).getClass();
        if (surface == null) {
            yl8Var.Q(null);
            i37Var.n = null;
            return;
        }
        g37 g37Var = new g37(surface, this.c, this.d);
        i37Var.n = g37Var;
        yl8Var.Q(g37Var);
    }

    @Override
    public final void b(v01 v01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                e11 e11Var = (e11) obj2;
                e11Var.a.j(new o01(e11Var, this.c, (u01) obj, this.d, v01Var, (byte) 1), 0L);
                return;
            default:
                e11 e11Var2 = (e11) obj2;
                e11Var2.a.j(new o01(e11Var2, this.c, (z01) obj, this.d, v01Var, (byte) 0), 0L);
                return;
        }
    }

    public l01(e11 e11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = e11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public l01(i37 i37Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = i37Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class d01 implements o01, aw3, kv2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public d01(bw3 bw3Var, int i, int i2, b92 b92Var) {
        this.a = (byte) 2;
        this.b = bw3Var;
        this.c = i;
        this.d = i2;
        this.e = b92Var;
    }

    @Override
    public final void a(String str) {
        bw3 bw3Var = (bw3) this.b;
        b92 b92Var = (b92) this.e;
        Editable text = bw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof pm) && !(characterStyle instanceof j89)) {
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
            text.setSpan(bw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        zv3 zv3Var = bw3Var.U1;
        if (zv3Var != null) {
            zv3Var.e();
        }
        if (b92Var != null) {
            b92Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        a47 a47Var = (a47) this.b;
        Surface surface = (Surface) this.e;
        bn8 bn8Var = (bn8) obj;
        ((g27) a47Var.a.get()).getClass();
        if (surface == null) {
            bn8Var.Q(null);
            a47Var.n = null;
            return;
        }
        y37 y37Var = new y37(surface, this.c, this.d);
        a47Var.n = y37Var;
        bn8Var.Q(y37Var);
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

    public d01(a47 a47Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = a47Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

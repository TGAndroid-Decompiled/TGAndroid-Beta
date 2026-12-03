package defpackage;

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;
public final class c01 implements n01, yv3, kv2 {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;

    public c01(zv3 zv3Var, int i, int i2, b92 b92Var) {
        this.a = (byte) 2;
        this.b = zv3Var;
        this.c = i;
        this.d = i2;
        this.e = b92Var;
    }

    @Override
    public final void a(String str) {
        zv3 zv3Var = (zv3) this.b;
        b92 b92Var = (b92) this.e;
        Editable text = zv3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof om) && !(characterStyle instanceof z69)) {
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
            text.setSpan(zv3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        xv3 xv3Var = zv3Var.U1;
        if (xv3Var != null) {
            xv3Var.o();
        }
        if (b92Var != null) {
            b92Var.run();
        }
    }

    @Override
    public final void accept(Object obj) {
        o37 o37Var = (o37) this.b;
        Surface surface = (Surface) this.e;
        tl8 tl8Var = (tl8) obj;
        ((u17) o37Var.a.get()).getClass();
        if (surface == null) {
            tl8Var.Q(null);
            o37Var.n = null;
            return;
        }
        m37 m37Var = new m37(surface, this.c, this.d);
        o37Var.n = m37Var;
        tl8Var.Q(m37Var);
    }

    @Override
    public final void b(m01 m01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                v01 v01Var = (v01) obj2;
                v01Var.a.j(new f01(v01Var, this.c, (l01) obj, this.d, m01Var, (byte) 1), 0L);
                return;
            default:
                v01 v01Var2 = (v01) obj2;
                v01Var2.a.j(new f01(v01Var2, this.c, (q01) obj, this.d, m01Var, (byte) 0), 0L);
                return;
        }
    }

    public c01(v01 v01Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = v01Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public c01(o37 o37Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = o37Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}

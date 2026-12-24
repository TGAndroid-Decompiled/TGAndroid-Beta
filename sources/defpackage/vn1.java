package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class vn1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vn1(zv1 zv1Var, int i, int i2, CharacterStyle characterStyle, yd2 yd2Var) {
        this.d = zv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = yd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        byte b2 = this.c;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj3;
                zv1Var.Ac = i;
                zv1Var.Bc = b2;
                zv1Var.Cc = (CharacterStyle) obj2;
                ((yd2) obj).invalidate();
                return;
            default:
                v4d v4dVar = (v4d) obj;
                bm.g3(new ptc((y4d) obj3, new u4d(((Context) obj2).getApplicationContext(), i, b2, v4dVar), v4dVar, (byte) 13));
                return;
        }
    }

    public vn1(y4d y4dVar, Context context, int i, int i2, v4d v4dVar) {
        this.d = y4dVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = v4dVar;
    }
}

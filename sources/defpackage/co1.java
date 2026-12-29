package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class co1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public co1(yv1 yv1Var, int i, int i2, CharacterStyle characterStyle, pd2 pd2Var) {
        this.d = yv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = pd2Var;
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
                yv1 yv1Var = (yv1) obj3;
                yv1Var.Gc = i;
                yv1Var.Hc = b2;
                yv1Var.Ic = (CharacterStyle) obj2;
                ((pd2) obj).invalidate();
                return;
            default:
                zrf zrfVar = (zrf) obj;
                nm.h3(new def((csf) obj3, new yrf(((Context) obj2).getApplicationContext(), i, b2, zrfVar), zrfVar, (byte) 15));
                return;
        }
    }

    public co1(csf csfVar, Context context, int i, int i2, zrf zrfVar) {
        this.d = csfVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = zrfVar;
    }
}

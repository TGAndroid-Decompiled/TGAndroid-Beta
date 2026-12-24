package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class sp1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sp1(yx1 yx1Var, int i, int i2, CharacterStyle characterStyle, eg2 eg2Var) {
        this.d = yx1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = eg2Var;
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
                yx1 yx1Var = (yx1) obj3;
                yx1Var.Fc = i;
                yx1Var.Gc = b2;
                yx1Var.Hc = (CharacterStyle) obj2;
                ((eg2) obj).invalidate();
                return;
            default:
                led ledVar = (led) obj;
                cn.g3(new d0d((oed) obj3, new ked(((Context) obj2).getApplicationContext(), i, b2, ledVar), ledVar, (byte) 16));
                return;
        }
    }

    public sp1(oed oedVar, Context context, int i, int i2, led ledVar) {
        this.d = oedVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = ledVar;
    }
}

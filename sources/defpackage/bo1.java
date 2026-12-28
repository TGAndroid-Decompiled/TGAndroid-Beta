package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class bo1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bo1(yv1 yv1Var, int i, int i2, CharacterStyle characterStyle, od2 od2Var) {
        this.d = yv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = od2Var;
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
                ((od2) obj).invalidate();
                return;
            default:
                fof fofVar = (fof) obj;
                nm.h3(new ocf((iof) obj3, new eof(((Context) obj2).getApplicationContext(), i, b2, fofVar), fofVar, (byte) 13));
                return;
        }
    }

    public bo1(iof iofVar, Context context, int i, int i2, fof fofVar) {
        this.d = iofVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = fofVar;
    }
}

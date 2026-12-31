package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class hn1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hn1(wu1 wu1Var, int i, int i2, CharacterStyle characterStyle, hc2 hc2Var) {
        this.d = wu1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = hc2Var;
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
                wu1 wu1Var = (wu1) obj3;
                wu1Var.Gc = i;
                wu1Var.Hc = b2;
                wu1Var.Ic = (CharacterStyle) obj2;
                ((hc2) obj).invalidate();
                return;
            default:
                zzf zzfVar = (zzf) obj;
                pm.h3(new gmf((c0g) obj3, new yzf(((Context) obj2).getApplicationContext(), i, b2, zzfVar), zzfVar, (byte) 15));
                return;
        }
    }

    public hn1(c0g c0gVar, Context context, int i, int i2, zzf zzfVar) {
        this.d = c0gVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = zzfVar;
    }
}

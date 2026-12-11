package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class ao1 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ao1(hw1 hw1Var, int i, int i2, CharacterStyle characterStyle, td2 td2Var) {
        this.d = hw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = td2Var;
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
                hw1 hw1Var = (hw1) obj3;
                hw1Var.yc = i;
                hw1Var.zc = b2;
                hw1Var.Ac = (CharacterStyle) obj2;
                ((td2) obj).invalidate();
                return;
            default:
                kzc kzcVar = (kzc) obj;
                am.f3(new nyc((nzc) obj3, new jzc(((Context) obj2).getApplicationContext(), i, b2, kzcVar), kzcVar, (byte) 1));
                return;
        }
    }

    public ao1(nzc nzcVar, Context context, int i, int i2, kzc kzcVar) {
        this.d = nzcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = kzcVar;
    }
}

package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class uo1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public uo1(zw1 zw1Var, int i, int i2, CharacterStyle characterStyle, bf2 bf2Var) {
        this.d = zw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = bf2Var;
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
                zw1 zw1Var = (zw1) obj3;
                zw1Var.Bc = i;
                zw1Var.Cc = b2;
                zw1Var.Dc = (CharacterStyle) obj2;
                ((bf2) obj).invalidate();
                return;
            default:
                ybd ybdVar = (ybd) obj;
                cm.f3(new i4d((bcd) obj3, new xbd(((Context) obj2).getApplicationContext(), i, b2, ybdVar), ybdVar, (byte) 8));
                return;
        }
    }

    public uo1(bcd bcdVar, Context context, int i, int i2, ybd ybdVar) {
        this.d = bcdVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = ybdVar;
    }
}

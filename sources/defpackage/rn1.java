package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class rn1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rn1(zv1 zv1Var, int i, int i2, CharacterStyle characterStyle, bd2 bd2Var) {
        this.d = zv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = bd2Var;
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
                zv1Var.oc = i;
                zv1Var.pc = b2;
                zv1Var.qc = (CharacterStyle) obj2;
                ((bd2) obj).invalidate();
                return;
            default:
                buc bucVar = (buc) obj;
                hm.c3(new c9c((euc) obj3, new auc(((Context) obj2).getApplicationContext(), i, b2, bucVar), bucVar, (byte) 22));
                return;
        }
    }

    public rn1(euc eucVar, Context context, int i, int i2, buc bucVar) {
        this.d = eucVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = bucVar;
    }
}

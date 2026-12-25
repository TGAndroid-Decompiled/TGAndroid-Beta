package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class qp1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qp1(wx1 wx1Var, int i, int i2, CharacterStyle characterStyle, dg2 dg2Var) {
        this.d = wx1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = dg2Var;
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
                wx1 wx1Var = (wx1) obj3;
                wx1Var.Fc = i;
                wx1Var.Gc = b2;
                wx1Var.Hc = (CharacterStyle) obj2;
                ((dg2) obj).invalidate();
                return;
            default:
                bdd bddVar = (bdd) obj;
                cn.g3(new l1d((edd) obj3, new add(((Context) obj2).getApplicationContext(), i, b2, bddVar), bddVar, (byte) 13));
                return;
        }
    }

    public qp1(edd eddVar, Context context, int i, int i2, bdd bddVar) {
        this.d = eddVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = bddVar;
    }
}

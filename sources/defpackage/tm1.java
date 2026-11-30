package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class tm1 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tm1(cv1 cv1Var, int i, int i2, CharacterStyle characterStyle, fc2 fc2Var) {
        this.d = cv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = fc2Var;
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
                cv1 cv1Var = (cv1) obj3;
                cv1Var.pc = i;
                cv1Var.qc = b2;
                cv1Var.rc = (CharacterStyle) obj2;
                ((fc2) obj).invalidate();
                return;
            default:
                cvc cvcVar = (cvc) obj;
                hl.d3(new twb((fvc) obj3, new bvc(((Context) obj2).getApplicationContext(), i, b2, cvcVar), cvcVar, (byte) 28));
                return;
        }
    }

    public tm1(fvc fvcVar, Context context, int i, int i2, cvc cvcVar) {
        this.d = fvcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = cvcVar;
    }
}

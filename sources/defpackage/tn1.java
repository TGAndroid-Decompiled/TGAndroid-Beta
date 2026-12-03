package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class tn1 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tn1(cw1 cw1Var, int i, int i2, CharacterStyle characterStyle, md2 md2Var) {
        this.d = cw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = md2Var;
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
                cw1 cw1Var = (cw1) obj3;
                cw1Var.pc = i;
                cw1Var.qc = b2;
                cw1Var.rc = (CharacterStyle) obj2;
                ((md2) obj).invalidate();
                return;
            default:
                cxc cxcVar = (cxc) obj;
                pl.e3(new tyb((fxc) obj3, new bxc(((Context) obj2).getApplicationContext(), i, b2, cxcVar), cxcVar, (byte) 28));
                return;
        }
    }

    public tn1(fxc fxcVar, Context context, int i, int i2, cxc cxcVar) {
        this.d = fxcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = cxcVar;
    }
}

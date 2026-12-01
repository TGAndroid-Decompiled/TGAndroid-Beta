package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class fn1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fn1(ov1 ov1Var, int i, int i2, CharacterStyle characterStyle, yc2 yc2Var) {
        this.d = ov1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = yc2Var;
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
                ov1 ov1Var = (ov1) obj3;
                ov1Var.pc = i;
                ov1Var.qc = b2;
                ov1Var.rc = (CharacterStyle) obj2;
                ((yc2) obj).invalidate();
                return;
            default:
                cwc cwcVar = (cwc) obj;
                gl.d3(new gyb((fwc) obj3, new bwc(((Context) obj2).getApplicationContext(), i, b2, cwcVar), cwcVar, (byte) 27));
                return;
        }
    }

    public fn1(fwc fwcVar, Context context, int i, int i2, cwc cwcVar) {
        this.d = fwcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = cwcVar;
    }
}

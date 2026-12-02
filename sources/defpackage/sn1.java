package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class sn1 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sn1(bw1 bw1Var, int i, int i2, CharacterStyle characterStyle, ld2 ld2Var) {
        this.d = bw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = ld2Var;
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
                bw1 bw1Var = (bw1) obj3;
                bw1Var.pc = i;
                bw1Var.qc = b2;
                bw1Var.rc = (CharacterStyle) obj2;
                ((ld2) obj).invalidate();
                return;
            default:
                cxc cxcVar = (cxc) obj;
                ol.d3(new uyb((fxc) obj3, new bxc(((Context) obj2).getApplicationContext(), i, b2, cxcVar), cxcVar, (byte) 28));
                return;
        }
    }

    public sn1(fxc fxcVar, Context context, int i, int i2, cxc cxcVar) {
        this.d = fxcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = cxcVar;
    }
}

package defpackage;

import android.content.Context;
public final class dnb extends yk5 {
    public final io r;

    public dnb(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i;
        io ioVar = new io(context, true, true, true);
        this.r = ioVar;
        ioVar.b(0.45f, 240L, r63.h);
        if (jh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ioVar.setGravity(i);
        ioVar.setTextSize(am.M(15.0f));
        ioVar.setTypeface(am.o());
        hxb.U(ioVar, jwb.L6, ewbVar);
        addView(ioVar, b1f.d(-2, 24.0f, (jh6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        hxb.h(jwb.h5, ewbVar, this);
    }
}

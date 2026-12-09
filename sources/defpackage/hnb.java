package defpackage;

import android.content.Context;
public final class hnb extends zk5 {
    public final io r;

    public hnb(Context context, iwb iwbVar) {
        super(context, iwbVar);
        int i;
        io ioVar = new io(context, true, true, true);
        this.r = ioVar;
        ioVar.b(0.45f, 240L, t63.h);
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ioVar.setGravity(i);
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setTypeface(bm.o());
        lxb.U(ioVar, nwb.L6, iwbVar);
        addView(ioVar, k1f.d(-2, 24.0f, (kh6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        lxb.h(nwb.h5, iwbVar, this);
    }
}

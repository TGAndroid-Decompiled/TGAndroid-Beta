package defpackage;

import android.view.View;
public final class bu1 implements kgc {
    public final byte a;
    public final qfb b;
    public final View c;
    public final nx0 d;

    public bu1(nx0 nx0Var, qfb qfbVar, View view, byte b) {
        this.a = b;
        this.d = nx0Var;
        this.b = qfbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        jfb jfbVar = null;
        View view = this.c;
        qfb qfbVar = this.b;
        nx0 nx0Var = this.d;
        switch (b) {
            case 0:
                gu1 gu1Var = (gu1) nx0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hl.d3(new lj1(gu1Var, l2, (byte) 23));
                    gu1Var.dismiss();
                    qfbVar.Y(null);
                } else {
                    if ((view instanceof gia) && view.isAttachedToWindow()) {
                        jfbVar = lfb.b((gia) view);
                    }
                    qfbVar.Y(jfbVar);
                }
                hl.d3(runnable);
                return;
            default:
                sya syaVar = (sya) nx0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hl.d3(new yaa(syaVar, l4, (byte) 17));
                    qfbVar.Y(null);
                    vwa vwaVar = syaVar.U2;
                    if (vwaVar != null) {
                        vwaVar.dismiss();
                        syaVar.U2 = null;
                    }
                } else {
                    if ((view instanceof gia) && view.isAttachedToWindow()) {
                        jfbVar = lfb.b((gia) view);
                    }
                    qfbVar.Y(jfbVar);
                }
                hl.d3(runnable2);
                return;
        }
    }
}

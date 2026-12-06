package defpackage;

import android.view.View;
public final class fv1 implements jkc {
    public final byte a;
    public final kjb b;
    public final View c;
    public final qy0 d;

    public fv1(qy0 qy0Var, kjb kjbVar, View view, byte b) {
        this.a = b;
        this.d = qy0Var;
        this.b = kjbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        djb djbVar = null;
        View view = this.c;
        kjb kjbVar = this.b;
        qy0 qy0Var = this.d;
        switch (b) {
            case 0:
                kv1 kv1Var = (kv1) qy0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ul.e3(new qk1(kv1Var, l2, (byte) 23));
                    kv1Var.dismiss();
                    kjbVar.Y(null);
                } else {
                    if ((view instanceof tla) && view.isAttachedToWindow()) {
                        djbVar = fjb.b((tla) view);
                    }
                    kjbVar.Y(djbVar);
                }
                ul.e3(runnable);
                return;
            default:
                m2b m2bVar = (m2b) qy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ul.e3(new b4a(m2bVar, l4, (byte) 29));
                    kjbVar.Y(null);
                    p0b p0bVar = m2bVar.Q2;
                    if (p0bVar != null) {
                        p0bVar.dismiss();
                        m2bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof tla) && view.isAttachedToWindow()) {
                        djbVar = fjb.b((tla) view);
                    }
                    kjbVar.Y(djbVar);
                }
                ul.e3(runnable2);
                return;
        }
    }
}

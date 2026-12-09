package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class rp1 implements hlc {
    public final byte a;
    public final Object b;
    public final Object c;

    public rp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        vd2 vd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                pa7 pa7Var = kw1Var.v5;
                if (view instanceof vd2) {
                    vd2Var = (vd2) view;
                }
                kw1Var.m6(uRLSpan, false, pa7Var, vd2Var);
                return Boolean.TRUE;
            default:
                return dp8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

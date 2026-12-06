package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class np1 implements nkc {
    public final byte a;
    public final Object b;
    public final Object c;

    public np1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        qd2 qd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                k97 k97Var = gw1Var.v5;
                if (view instanceof qd2) {
                    qd2Var = (qd2) view;
                }
                gw1Var.m6(uRLSpan, false, k97Var, qd2Var);
                return Boolean.TRUE;
            default:
                return wn8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

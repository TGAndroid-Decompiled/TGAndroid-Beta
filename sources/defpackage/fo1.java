package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class fo1 implements ogc {
    public final byte a;
    public final Object b;
    public final Object c;

    public fo1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        fc2 fc2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                a77 a77Var = cv1Var.v5;
                if (view instanceof fc2) {
                    fc2Var = (fc2) view;
                }
                cv1Var.l6(uRLSpan, false, a77Var, fc2Var);
                return Boolean.TRUE;
            default:
                return nk8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

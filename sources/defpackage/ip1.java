package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class ip1 implements ric {
    public final byte a;
    public final Object b;
    public final Object c;

    public ip1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        md2 md2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cw1 cw1Var = (cw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                u87 u87Var = cw1Var.v5;
                if (view instanceof md2) {
                    md2Var = (md2) view;
                }
                cw1Var.m6(uRLSpan, false, u87Var, md2Var);
                return Boolean.TRUE;
            default:
                return im8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

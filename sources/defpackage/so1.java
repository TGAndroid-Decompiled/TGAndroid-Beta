package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class so1 implements whc {
    public final byte a;
    public final Object b;
    public final Object c;

    public so1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        yc2 yc2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                z77 z77Var = ov1Var.v5;
                if (view instanceof yc2) {
                    yc2Var = (yc2) view;
                }
                ov1Var.m6(uRLSpan, false, z77Var, yc2Var);
                return Boolean.TRUE;
            default:
                return sl8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

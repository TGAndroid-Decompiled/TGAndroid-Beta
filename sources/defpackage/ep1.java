package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class ep1 implements sfc {
    public final byte a;
    public final Object b;
    public final Object c;

    public ep1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        bd2 bd2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                s67 s67Var = zv1Var.v5;
                if (view instanceof bd2) {
                    bd2Var = (bd2) view;
                }
                zv1Var.m6(uRLSpan, false, s67Var, bd2Var);
                return Boolean.TRUE;
            default:
                return oj8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

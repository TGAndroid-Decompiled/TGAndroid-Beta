package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class fp1 implements ric {
    public final byte a;
    public final Object b;
    public final Object c;

    public fp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        ld2 ld2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                t87 t87Var = bw1Var.v5;
                if (view instanceof ld2) {
                    ld2Var = (ld2) view;
                }
                bw1Var.m6(uRLSpan, false, t87Var, ld2Var);
                return Boolean.TRUE;
            default:
                return im8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

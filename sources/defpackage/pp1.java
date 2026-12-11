package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class pp1 implements ykc {
    public final byte a;
    public final Object b;
    public final Object c;

    public pp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object a(Object obj) {
        byte b = this.a;
        td2 td2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                ca7 ca7Var = hw1Var.v5;
                if (view instanceof td2) {
                    td2Var = (td2) view;
                }
                hw1Var.n6(uRLSpan, false, ca7Var, td2Var);
                return Boolean.TRUE;
            default:
                return to8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

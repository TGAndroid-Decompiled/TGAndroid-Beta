package defpackage;

import android.text.style.URLSpan;
import android.view.View;
public final class fo1 implements hfc {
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
        ec2 ec2Var = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj3;
                View view = (View) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                y57 y57Var = cv1Var.v5;
                if (view instanceof ec2) {
                    ec2Var = (ec2) view;
                }
                cv1Var.l6(uRLSpan, false, y57Var, ec2Var);
                return Boolean.TRUE;
            default:
                return ej8.d((View) obj, (String) obj3, (String) obj2, null, null);
        }
    }
}

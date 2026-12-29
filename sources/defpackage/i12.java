package defpackage;

import android.view.KeyEvent;
public final class i12 implements rbf {
    public final byte a;
    public final KeyEvent.Callback b;

    public i12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                w22 w22Var = (w22) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                y12 y12Var = w22Var.b2;
                y12Var.setText(charSequence);
                y12Var.A(charSequence.length(), charSequence.length());
                w22Var.H0();
                return;
            case 1:
                w22 w22Var2 = (w22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                w12 w12Var = w22Var2.Q1;
                w12Var.setText(charSequence2);
                w12Var.A(charSequence2.length(), charSequence2.length());
                w22Var2.H0();
                return;
            default:
                jd1 jd1Var = (jd1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                ad1 ad1Var = jd1Var.f;
                ad1Var.setText((CharSequence) obj);
                ad1Var.l();
                ad1Var.m(true);
                yc1 yc1Var = jd1Var.g0;
                nm.r(yc1Var);
                yc1Var.run();
                return;
        }
    }
}

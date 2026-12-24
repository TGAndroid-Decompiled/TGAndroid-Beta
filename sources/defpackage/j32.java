package defpackage;

import android.view.KeyEvent;
public final class j32 implements hyc {
    public final byte a;
    public final KeyEvent.Callback b;

    public j32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                a52 a52Var = (a52) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                a42 a42Var = a52Var.b2;
                a42Var.setText(charSequence);
                a42Var.A(charSequence.length(), charSequence.length());
                a52Var.H0();
                return;
            case 1:
                a52 a52Var2 = (a52) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                x32 x32Var = a52Var2.Q1;
                x32Var.setText(charSequence2);
                x32Var.A(charSequence2.length(), charSequence2.length());
                a52Var2.H0();
                return;
            default:
                xe1 xe1Var = (xe1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                ne1 ne1Var = xe1Var.f;
                ne1Var.setText((CharSequence) obj);
                ne1Var.l();
                ne1Var.m(true);
                le1 le1Var = xe1Var.g0;
                cn.r(le1Var);
                le1Var.run();
                return;
        }
    }
}

package defpackage;

import android.view.KeyEvent;
public final class e02 implements vjf {
    public final byte a;
    public final KeyEvent.Callback b;

    public e02(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                u02 u02Var = s12Var.b2;
                u02Var.setText(charSequence);
                u02Var.A(charSequence.length(), charSequence.length());
                s12Var.H0();
                return;
            case 1:
                s12 s12Var2 = (s12) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                s02 s02Var = s12Var2.Q1;
                s02Var.setText(charSequence2);
                s02Var.A(charSequence2.length(), charSequence2.length());
                s12Var2.H0();
                return;
            default:
                uc1 uc1Var = (uc1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                lc1 lc1Var = uc1Var.f;
                lc1Var.setText((CharSequence) obj);
                lc1Var.l();
                lc1Var.m(true);
                jc1 jc1Var = uc1Var.g0;
                pm.r(jc1Var);
                jc1Var.run();
                return;
        }
    }
}

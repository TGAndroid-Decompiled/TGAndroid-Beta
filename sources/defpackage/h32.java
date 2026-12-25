package defpackage;

import android.view.KeyEvent;
public final class h32 implements zwc {
    public final byte a;
    public final KeyEvent.Callback b;

    public h32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                y42 y42Var = (y42) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                y32 y32Var = y42Var.b2;
                y32Var.setText(charSequence);
                y32Var.A(charSequence.length(), charSequence.length());
                y42Var.H0();
                return;
            case 1:
                y42 y42Var2 = (y42) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                v32 v32Var = y42Var2.Q1;
                v32Var.setText(charSequence2);
                v32Var.A(charSequence2.length(), charSequence2.length());
                y42Var2.H0();
                return;
            default:
                ve1 ve1Var = (ve1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                le1 le1Var = ve1Var.f;
                le1Var.setText((CharSequence) obj);
                le1Var.l();
                le1Var.m(true);
                je1 je1Var = ve1Var.g0;
                cn.r(je1Var);
                je1Var.run();
                return;
        }
    }
}

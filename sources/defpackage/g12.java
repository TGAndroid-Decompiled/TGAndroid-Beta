package defpackage;

import android.view.KeyEvent;
public final class g12 implements nic {
    public final byte a;
    public final KeyEvent.Callback b;

    public g12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                x22 x22Var = (x22) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                x12 x12Var = x22Var.Y1;
                x12Var.setText(charSequence);
                x12Var.A(charSequence.length(), charSequence.length());
                x22Var.H0();
                return;
            case 1:
                x22 x22Var2 = (x22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                u12 u12Var = x22Var2.N1;
                u12Var.setText(charSequence2);
                u12Var.A(charSequence2.length(), charSequence2.length());
                x22Var2.H0();
                return;
            default:
                uc1 uc1Var = (uc1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                kc1 kc1Var = uc1Var.f;
                kc1Var.setText((CharSequence) obj);
                kc1Var.l();
                kc1Var.m(true);
                ic1 ic1Var = uc1Var.d0;
                pl.r(ic1Var);
                ic1Var.run();
                return;
        }
    }
}

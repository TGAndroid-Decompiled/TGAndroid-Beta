package defpackage;

import android.view.KeyEvent;
public final class f12 implements nic {
    public final byte a;
    public final KeyEvent.Callback b;

    public f12(KeyEvent.Callback callback, byte b) {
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
                w12 w12Var = w22Var.Y1;
                w12Var.setText(charSequence);
                w12Var.A(charSequence.length(), charSequence.length());
                w22Var.H0();
                return;
            case 1:
                w22 w22Var2 = (w22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                t12 t12Var = w22Var2.N1;
                t12Var.setText(charSequence2);
                t12Var.A(charSequence2.length(), charSequence2.length());
                w22Var2.H0();
                return;
            default:
                tc1 tc1Var = (tc1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                jc1 jc1Var = tc1Var.f;
                jc1Var.setText((CharSequence) obj);
                jc1Var.l();
                jc1Var.m(true);
                hc1 hc1Var = tc1Var.d0;
                ol.r(hc1Var);
                hc1Var.run();
                return;
        }
    }
}

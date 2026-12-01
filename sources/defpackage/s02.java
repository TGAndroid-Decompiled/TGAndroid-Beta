package defpackage;

import android.view.KeyEvent;
public final class s02 implements shc {
    public final byte a;
    public final KeyEvent.Callback b;

    public s02(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                j22 j22Var = (j22) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                j12 j12Var = j22Var.Y1;
                j12Var.setText(charSequence);
                j12Var.A(charSequence.length(), charSequence.length());
                j22Var.H0();
                return;
            case 1:
                j22 j22Var2 = (j22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                g12 g12Var = j22Var2.N1;
                g12Var.setText(charSequence2);
                g12Var.A(charSequence2.length(), charSequence2.length());
                j22Var2.H0();
                return;
            default:
                hc1 hc1Var = (hc1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                xb1 xb1Var = hc1Var.f;
                xb1Var.setText((CharSequence) obj);
                xb1Var.l();
                xb1Var.m(true);
                vb1 vb1Var = hc1Var.d0;
                gl.r(vb1Var);
                vb1Var.run();
                return;
        }
    }
}

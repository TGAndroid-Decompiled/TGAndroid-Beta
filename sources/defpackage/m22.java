package defpackage;

import android.view.KeyEvent;
public final class m22 implements vvc {
    public final byte a;
    public final KeyEvent.Callback b;

    public m22(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                d42 d42Var = (d42) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                d32 d32Var = d42Var.b2;
                d32Var.setText(charSequence);
                d32Var.A(charSequence.length(), charSequence.length());
                d42Var.H0();
                return;
            case 1:
                d42 d42Var2 = (d42) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                a32 a32Var = d42Var2.Q1;
                a32Var.setText(charSequence2);
                a32Var.A(charSequence2.length(), charSequence2.length());
                d42Var2.H0();
                return;
            default:
                yd1 yd1Var = (yd1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                od1 od1Var = yd1Var.f;
                od1Var.setText((CharSequence) obj);
                od1Var.l();
                od1Var.m(true);
                md1 md1Var = yd1Var.g0;
                cm.r(md1Var);
                md1Var.run();
                return;
        }
    }
}

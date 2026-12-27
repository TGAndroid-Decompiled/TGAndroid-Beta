package defpackage;

import android.view.KeyEvent;
public final class c32 implements nhe {
    public final byte a;
    public final KeyEvent.Callback b;

    public c32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                t42 t42Var = (t42) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                t32 t32Var = t42Var.b2;
                t32Var.setText(charSequence);
                t32Var.A(charSequence.length(), charSequence.length());
                t42Var.H0();
                return;
            case 1:
                t42 t42Var2 = (t42) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                q32 q32Var = t42Var2.Q1;
                q32Var.setText(charSequence2);
                q32Var.A(charSequence2.length(), charSequence2.length());
                t42Var2.H0();
                return;
            default:
                re1 re1Var = (re1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                he1 he1Var = re1Var.f;
                he1Var.setText((CharSequence) obj);
                he1Var.l();
                he1Var.m(true);
                fe1 fe1Var = re1Var.g0;
                an.r(fe1Var);
                fe1Var.run();
                return;
        }
    }
}

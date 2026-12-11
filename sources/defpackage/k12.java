package defpackage;

import android.view.KeyEvent;
public final class k12 implements ukc {
    public final byte a;
    public final KeyEvent.Callback b;

    public k12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                b32 b32Var = (b32) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                b22 b22Var = b32Var.Y1;
                b22Var.setText(charSequence);
                b22Var.A(charSequence.length(), charSequence.length());
                b32Var.H0();
                return;
            case 1:
                b32 b32Var2 = (b32) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                y12 y12Var = b32Var2.N1;
                y12Var.setText(charSequence2);
                y12Var.A(charSequence2.length(), charSequence2.length());
                b32Var2.H0();
                return;
            default:
                ed1 ed1Var = (ed1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                uc1 uc1Var = ed1Var.f;
                uc1Var.setText((CharSequence) obj);
                uc1Var.l();
                uc1Var.m(true);
                sc1 sc1Var = ed1Var.d0;
                am.r(sc1Var);
                sc1Var.run();
                return;
        }
    }
}

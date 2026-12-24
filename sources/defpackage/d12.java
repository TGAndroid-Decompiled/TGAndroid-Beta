package defpackage;

import android.view.KeyEvent;
public final class d12 implements zpc {
    public final byte a;
    public final KeyEvent.Callback b;

    public d12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                u22 u22Var = (u22) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                u12 u12Var = u22Var.Y1;
                u12Var.setText(charSequence);
                u12Var.A(charSequence.length(), charSequence.length());
                u22Var.H0();
                return;
            case 1:
                u22 u22Var2 = (u22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                r12 r12Var = u22Var2.N1;
                r12Var.setText(charSequence2);
                r12Var.A(charSequence2.length(), charSequence2.length());
                u22Var2.H0();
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
                bm.r(sc1Var);
                sc1Var.run();
                return;
        }
    }
}

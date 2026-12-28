package defpackage;

import android.view.KeyEvent;
public final class h12 implements a8f {
    public final byte a;
    public final KeyEvent.Callback b;

    public h12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                v22 v22Var = (v22) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                x12 x12Var = v22Var.b2;
                x12Var.setText(charSequence);
                x12Var.A(charSequence.length(), charSequence.length());
                v22Var.H0();
                return;
            case 1:
                v22 v22Var2 = (v22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                v12 v12Var = v22Var2.Q1;
                v12Var.setText(charSequence2);
                v12Var.A(charSequence2.length(), charSequence2.length());
                v22Var2.H0();
                return;
            default:
                id1 id1Var = (id1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                zc1 zc1Var = id1Var.f;
                zc1Var.setText((CharSequence) obj);
                zc1Var.l();
                zc1Var.m(true);
                xc1 xc1Var = id1Var.g0;
                nm.r(xc1Var);
                xc1Var.run();
                return;
        }
    }
}

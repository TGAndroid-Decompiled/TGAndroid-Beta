package defpackage;

import android.view.KeyEvent;
public final class d12 implements ofc {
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
                o22 o22Var = (o22) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                q12 q12Var = o22Var.B2;
                q12Var.setText(charSequence);
                q12Var.w(charSequence.length(), charSequence.length());
                o22Var.j1();
                return;
            case 1:
                o22 o22Var2 = (o22) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                s12 s12Var = o22Var2.M2;
                s12Var.setText(charSequence2);
                s12Var.w(charSequence2.length(), charSequence2.length());
                o22Var2.j1();
                return;
            default:
                vc1 vc1Var = (vc1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                lc1 lc1Var = vc1Var.f;
                lc1Var.setText((CharSequence) obj);
                lc1Var.d();
                lc1Var.k(true);
                jc1 jc1Var = vc1Var.d0;
                hm.r(jc1Var);
                jc1Var.run();
                return;
        }
    }
}

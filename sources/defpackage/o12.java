package defpackage;

import android.view.KeyEvent;
public final class o12 implements dlc {
    public final byte a;
    public final KeyEvent.Callback b;

    public o12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                f32 f32Var = (f32) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                f22 f22Var = f32Var.Y1;
                f22Var.setText(charSequence);
                f22Var.A(charSequence.length(), charSequence.length());
                f32Var.H0();
                return;
            case 1:
                f32 f32Var2 = (f32) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                c22 c22Var = f32Var2.N1;
                c22Var.setText(charSequence2);
                c22Var.A(charSequence2.length(), charSequence2.length());
                f32Var2.H0();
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

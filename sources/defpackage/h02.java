package defpackage;

import android.view.KeyEvent;
public final class h02 implements dfc {
    public final byte a;
    public final KeyEvent.Callback b;

    public h02(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) callback;
                CharSequence charSequence = (CharSequence) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                u02 u02Var = s12Var.B2;
                u02Var.setText(charSequence);
                u02Var.w(charSequence.length(), charSequence.length());
                s12Var.j1();
                return;
            case 1:
                s12 s12Var2 = (s12) callback;
                CharSequence charSequence2 = (CharSequence) obj;
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                w02 w02Var = s12Var2.M2;
                w02Var.setText(charSequence2);
                w02Var.w(charSequence2.length(), charSequence2.length());
                s12Var2.j1();
                return;
            default:
                wb1 wb1Var = (wb1) callback;
                Integer num5 = (Integer) obj2;
                Integer num6 = (Integer) obj3;
                Boolean bool3 = (Boolean) obj4;
                mb1 mb1Var = wb1Var.f;
                mb1Var.setText((CharSequence) obj);
                mb1Var.d();
                mb1Var.k(true);
                jb1 jb1Var = wb1Var.d0;
                gl.r(jb1Var);
                jb1Var.run();
                return;
        }
    }
}

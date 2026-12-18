package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dg implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public dg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        co9 co9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ee eeVar = (ee) obj2;
                bg bgVar = (bg) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !eeVar.isShowing()) {
                    return false;
                }
                bgVar.p(eeVar, 0);
                return true;
            case 1:
                rl1 rl1Var = (rl1) obj2;
                njb njbVar = (njb) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                xk1 xk1Var = new xk1(rl1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = xk1Var;
                rl1Var.J0.setLoading(true);
                twoStepVerificationActivity.F0(new yk1(rl1Var, njbVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                v92 v92Var = (v92) obj;
                y92 y92Var = (y92) ((w92) obj2).e;
                a7c a7cVar = y92Var.O;
                if (i != 5) {
                    return false;
                }
                View I = a7cVar.I(v92Var);
                if (I != null) {
                    co9Var = a7cVar.W(I);
                }
                if (co9Var != null && (b = co9Var.b()) != -1) {
                    int i2 = b - y92Var.I0;
                    int i3 = y92Var.e0;
                    if (i2 == i3 - 1) {
                        if (i3 < y92Var.b0) {
                            y92Var.c0();
                        } else {
                            y92Var.d.j(v92Var.getTextView());
                        }
                    } else {
                        co9 N = a7cVar.N(b + 1);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof nx8) {
                                ((nx8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                hx8 hx8Var = (hx8) obj;
                kx8 kx8Var = ((ix8) obj2).d;
                if (i != 5) {
                    return false;
                }
                a7c a7cVar2 = kx8Var.c;
                View I2 = a7cVar2.I(hx8Var);
                if (I2 != null) {
                    co9Var = a7cVar2.W(I2);
                }
                if (co9Var != null && (b2 = co9Var.b()) != -1) {
                    int i4 = b2 - kx8Var.r0;
                    int i5 = kx8Var.H;
                    if (i4 == i5 - 1) {
                        if (i5 < kx8Var.n) {
                            kx8Var.o0();
                        } else {
                            cm.w1(hx8Var.getTextView());
                        }
                    } else {
                        co9 N2 = kx8Var.c.N(b2 + 1);
                        if (N2 != null) {
                            View view2 = N2.a;
                            if (view2 instanceof nx8) {
                                ((nx8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

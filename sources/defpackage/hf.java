package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class hf implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public hf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        ub9 ub9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                id idVar = (id) obj2;
                ff ffVar = (ff) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !idVar.isShowing()) {
                    return false;
                }
                ffVar.u(idVar, 0);
                return true;
            case 1:
                kj1 kj1Var = (kj1) obj2;
                q5b q5bVar = (q5b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = ri1Var;
                kj1Var.G0.setLoading(true);
                twoStepVerificationActivity.w0(new si1(kj1Var, q5bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                f72 f72Var = (f72) obj;
                h72 h72Var = (h72) ((s20) obj2).e;
                nsb nsbVar = h72Var.s;
                if (i != 5) {
                    return false;
                }
                View G = nsbVar.G(f72Var);
                if (G != null) {
                    ub9Var = nsbVar.U(G);
                }
                if (ub9Var != null && (b = ub9Var.b()) != -1) {
                    int i2 = b - h72Var.u0;
                    int i3 = h72Var.N;
                    if (i2 == i3 - 1) {
                        if (i3 < h72Var.K) {
                            h72Var.O();
                        } else {
                            hl.u1(f72Var.getTextView());
                        }
                    } else {
                        ub9 L = nsbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof kl8) {
                                ((kl8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                el8 el8Var = (el8) obj;
                hl8 hl8Var = ((fl8) obj2).d;
                if (i != 5) {
                    return false;
                }
                nsb nsbVar2 = hl8Var.c;
                View G2 = nsbVar2.G(el8Var);
                if (G2 != null) {
                    ub9Var = nsbVar2.U(G2);
                }
                if (ub9Var != null && (b2 = ub9Var.b()) != -1) {
                    int i4 = b2 - hl8Var.o0;
                    int i5 = hl8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < hl8Var.n) {
                            hl8Var.g0();
                        } else {
                            hl.u1(el8Var.getTextView());
                        }
                    } else {
                        ub9 L2 = hl8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof kl8) {
                                ((kl8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

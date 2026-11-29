package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ig implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ig(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        xa9 xa9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ie ieVar = (ie) obj2;
                gg ggVar = (gg) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !ieVar.isShowing()) {
                    return false;
                }
                ggVar.v(ieVar, 0);
                return true;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                q4b q4bVar = (q4b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                pj1 pj1Var = new pj1(jk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = pj1Var;
                jk1Var.G0.setLoading(true);
                twoStepVerificationActivity.x0(new qj1(jk1Var, q4bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                b82 b82Var = (b82) obj;
                d82 d82Var = (d82) ((s30) obj2).e;
                srb srbVar = d82Var.s;
                if (i != 5) {
                    return false;
                }
                View G = srbVar.G(b82Var);
                if (G != null) {
                    xa9Var = srbVar.U(G);
                }
                if (xa9Var != null && (b = xa9Var.b()) != -1) {
                    int i2 = b - d82Var.u0;
                    int i3 = d82Var.N;
                    if (i2 == i3 - 1) {
                        if (i3 < d82Var.K) {
                            d82Var.O();
                        } else {
                            hm.t1(b82Var.getTextView());
                        }
                    } else {
                        xa9 L = srbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof lk8) {
                                ((lk8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                fk8 fk8Var = (fk8) obj;
                ik8 ik8Var = ((gk8) obj2).d;
                if (i != 5) {
                    return false;
                }
                srb srbVar2 = ik8Var.c;
                View G2 = srbVar2.G(fk8Var);
                if (G2 != null) {
                    xa9Var = srbVar2.U(G2);
                }
                if (xa9Var != null && (b2 = xa9Var.b()) != -1) {
                    int i4 = b2 - ik8Var.o0;
                    int i5 = ik8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < ik8Var.n) {
                            ik8Var.h0();
                        } else {
                            hm.t1(fk8Var.getTextView());
                        }
                    } else {
                        xa9 L2 = ik8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof lk8) {
                                ((lk8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

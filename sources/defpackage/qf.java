package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qf implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public qf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        pd9 pd9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                qd qdVar = (qd) obj2;
                of ofVar = (of) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !qdVar.isShowing()) {
                    return false;
                }
                ofVar.n(qdVar, 0);
                return true;
            case 1:
                kk1 kk1Var = (kk1) obj2;
                p7b p7bVar = (p7b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                rj1 rj1Var = new rj1(kk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = rj1Var;
                kk1Var.G0.setLoading(true);
                twoStepVerificationActivity.x0(new sj1(kk1Var, p7bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                n82 n82Var = (n82) obj;
                p82 p82Var = (p82) ((q30) obj2).e;
                mub mubVar = p82Var.L;
                if (i != 5) {
                    return false;
                }
                View G = mubVar.G(n82Var);
                if (G != null) {
                    pd9Var = mubVar.U(G);
                }
                if (pd9Var != null && (b = pd9Var.b()) != -1) {
                    int i2 = b - p82Var.F0;
                    int i3 = p82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < p82Var.V) {
                            p82Var.c0();
                        } else {
                            p82Var.d.j(n82Var.getTextView());
                        }
                    } else {
                        pd9 L = mubVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof fn8) {
                                ((fn8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                zm8 zm8Var = (zm8) obj;
                cn8 cn8Var = ((an8) obj2).d;
                if (i != 5) {
                    return false;
                }
                mub mubVar2 = cn8Var.c;
                View G2 = mubVar2.G(zm8Var);
                if (G2 != null) {
                    pd9Var = mubVar2.U(G2);
                }
                if (pd9Var != null && (b2 = pd9Var.b()) != -1) {
                    int i4 = b2 - cn8Var.o0;
                    int i5 = cn8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < cn8Var.n) {
                            cn8Var.h0();
                        } else {
                            pl.v1(zm8Var.getTextView());
                        }
                    } else {
                        pd9 L2 = cn8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof fn8) {
                                ((fn8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

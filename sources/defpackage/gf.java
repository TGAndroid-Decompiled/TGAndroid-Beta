package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gf implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public gf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        vc9 vc9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                hd hdVar = (hd) obj2;
                ef efVar = (ef) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !hdVar.isShowing()) {
                    return false;
                }
                efVar.r(hdVar, 0);
                return true;
            case 1:
                wj1 wj1Var = (wj1) obj2;
                s6b s6bVar = (s6b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                dj1 dj1Var = new dj1(wj1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = dj1Var;
                wj1Var.G0.setLoading(true);
                twoStepVerificationActivity.w0(new ej1(wj1Var, s6bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                z72 z72Var = (z72) obj;
                b82 b82Var = (b82) ((c30) obj2).e;
                ptb ptbVar = b82Var.L;
                if (i != 5) {
                    return false;
                }
                View G = ptbVar.G(z72Var);
                if (G != null) {
                    vc9Var = ptbVar.U(G);
                }
                if (vc9Var != null && (b = vc9Var.b()) != -1) {
                    int i2 = b - b82Var.F0;
                    int i3 = b82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < b82Var.V) {
                            b82Var.c0();
                        } else {
                            b82Var.d.j(z72Var.getTextView());
                        }
                    } else {
                        vc9 L = ptbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof lm8) {
                                ((lm8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                fm8 fm8Var = (fm8) obj;
                im8 im8Var = ((gm8) obj2).d;
                if (i != 5) {
                    return false;
                }
                ptb ptbVar2 = im8Var.c;
                View G2 = ptbVar2.G(fm8Var);
                if (G2 != null) {
                    vc9Var = ptbVar2.U(G2);
                }
                if (vc9Var != null && (b2 = vc9Var.b()) != -1) {
                    int i4 = b2 - im8Var.o0;
                    int i5 = im8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < im8Var.n) {
                            im8Var.g0();
                        } else {
                            gl.u1(fm8Var.getTextView());
                        }
                    } else {
                        vc9 L2 = im8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof lm8) {
                                ((lm8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

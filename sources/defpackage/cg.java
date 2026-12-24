package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cg implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        cj9 cj9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                de deVar = (de) obj2;
                ag agVar = (ag) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !deVar.isShowing()) {
                    return false;
                }
                agVar.u(deVar, 0);
                return true;
            case 1:
                sk1 sk1Var = (sk1) obj2;
                pdb pdbVar = (pdb) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                yj1 yj1Var = new yj1(sk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = yj1Var;
                sk1Var.G0.setLoading(true);
                twoStepVerificationActivity.y0(new zj1(sk1Var, pdbVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                n82 n82Var = (n82) obj;
                q82 q82Var = (q82) ((o82) obj2).e;
                f1c f1cVar = q82Var.L;
                if (i != 5) {
                    return false;
                }
                View I = f1cVar.I(n82Var);
                if (I != null) {
                    cj9Var = f1cVar.W(I);
                }
                if (cj9Var != null && (b = cj9Var.b()) != -1) {
                    int i2 = b - q82Var.F0;
                    int i3 = q82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < q82Var.V) {
                            q82Var.c0();
                        } else {
                            q82Var.d.j(n82Var.getTextView());
                        }
                    } else {
                        cj9 N = f1cVar.N(b + 1);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof ms8) {
                                ((ms8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                gs8 gs8Var = (gs8) obj;
                js8 js8Var = ((hs8) obj2).d;
                if (i != 5) {
                    return false;
                }
                f1c f1cVar2 = js8Var.c;
                View I2 = f1cVar2.I(gs8Var);
                if (I2 != null) {
                    cj9Var = f1cVar2.W(I2);
                }
                if (cj9Var != null && (b2 = cj9Var.b()) != -1) {
                    int i4 = b2 - js8Var.o0;
                    int i5 = js8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < js8Var.n) {
                            js8Var.h0();
                        } else {
                            bm.x1(gs8Var.getTextView());
                        }
                    } else {
                        cj9 N2 = js8Var.c.N(b2 + 1);
                        if (N2 != null) {
                            View view2 = N2.a;
                            if (view2 instanceof ms8) {
                                ((ms8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

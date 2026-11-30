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
        na9 na9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                hd hdVar = (hd) obj2;
                ef efVar = (ef) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !hdVar.isShowing()) {
                    return false;
                }
                efVar.w(hdVar, 0);
                return true;
            case 1:
                kj1 kj1Var = (kj1) obj2;
                k4b k4bVar = (k4b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = ri1Var;
                kj1Var.G0.setLoading(true);
                twoStepVerificationActivity.w0(new si1(kj1Var, k4bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                e72 e72Var = (e72) obj;
                g72 g72Var = (g72) ((s20) obj2).e;
                frb frbVar = g72Var.s;
                if (i != 5) {
                    return false;
                }
                View G = frbVar.G(e72Var);
                if (G != null) {
                    na9Var = frbVar.U(G);
                }
                if (na9Var != null && (b = na9Var.b()) != -1) {
                    int i2 = b - g72Var.u0;
                    int i3 = g72Var.N;
                    if (i2 == i3 - 1) {
                        if (i3 < g72Var.K) {
                            g72Var.O();
                        } else {
                            gl.u1(e72Var.getTextView());
                        }
                    } else {
                        na9 L = frbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof bk8) {
                                ((bk8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                vj8 vj8Var = (vj8) obj;
                yj8 yj8Var = ((wj8) obj2).d;
                if (i != 5) {
                    return false;
                }
                frb frbVar2 = yj8Var.c;
                View G2 = frbVar2.G(vj8Var);
                if (G2 != null) {
                    na9Var = frbVar2.U(G2);
                }
                if (na9Var != null && (b2 = na9Var.b()) != -1) {
                    int i4 = b2 - yj8Var.o0;
                    int i5 = yj8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < yj8Var.n) {
                            yj8Var.f0();
                        } else {
                            gl.u1(vj8Var.getTextView());
                        }
                    } else {
                        na9 L2 = yj8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof bk8) {
                                ((bk8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

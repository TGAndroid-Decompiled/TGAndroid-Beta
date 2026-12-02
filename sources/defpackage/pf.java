package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pf implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public pf(Object obj, Object obj2, byte b) {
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
                pd pdVar = (pd) obj2;
                nf nfVar = (nf) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !pdVar.isShowing()) {
                    return false;
                }
                nfVar.n(pdVar, 0);
                return true;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                p7b p7bVar = (p7b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = qj1Var;
                jk1Var.G0.setLoading(true);
                twoStepVerificationActivity.x0(new rj1(jk1Var, p7bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                m82 m82Var = (m82) obj;
                o82 o82Var = (o82) ((p30) obj2).e;
                nub nubVar = o82Var.L;
                if (i != 5) {
                    return false;
                }
                View G = nubVar.G(m82Var);
                if (G != null) {
                    pd9Var = nubVar.U(G);
                }
                if (pd9Var != null && (b = pd9Var.b()) != -1) {
                    int i2 = b - o82Var.F0;
                    int i3 = o82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < o82Var.V) {
                            o82Var.c0();
                        } else {
                            o82Var.d.j(m82Var.getTextView());
                        }
                    } else {
                        pd9 L = nubVar.L(b + 1);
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
                nub nubVar2 = cn8Var.c;
                View G2 = nubVar2.G(zm8Var);
                if (G2 != null) {
                    pd9Var = nubVar2.U(G2);
                }
                if (pd9Var != null && (b2 = pd9Var.b()) != -1) {
                    int i4 = b2 - cn8Var.o0;
                    int i5 = cn8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < cn8Var.n) {
                            cn8Var.h0();
                        } else {
                            ol.u1(zm8Var.getTextView());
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

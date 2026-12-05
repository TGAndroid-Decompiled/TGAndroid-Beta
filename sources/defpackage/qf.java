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
        ue9 ue9Var = null;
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
                jk1 jk1Var = (jk1) obj2;
                c9b c9bVar = (c9b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = qj1Var;
                jk1Var.G0.setLoading(true);
                twoStepVerificationActivity.x0(new rj1(jk1Var, c9bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                m82 m82Var = (m82) obj;
                o82 o82Var = (o82) ((q30) obj2).e;
                bwb bwbVar = o82Var.L;
                if (i != 5) {
                    return false;
                }
                View G = bwbVar.G(m82Var);
                if (G != null) {
                    ue9Var = bwbVar.U(G);
                }
                if (ue9Var != null && (b = ue9Var.b()) != -1) {
                    int i2 = b - o82Var.F0;
                    int i3 = o82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < o82Var.V) {
                            o82Var.c0();
                        } else {
                            o82Var.d.j(m82Var.getTextView());
                        }
                    } else {
                        ue9 L = bwbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof mo8) {
                                ((mo8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                go8 go8Var = (go8) obj;
                jo8 jo8Var = ((ho8) obj2).d;
                if (i != 5) {
                    return false;
                }
                bwb bwbVar2 = jo8Var.c;
                View G2 = bwbVar2.G(go8Var);
                if (G2 != null) {
                    ue9Var = bwbVar2.U(G2);
                }
                if (ue9Var != null && (b2 = ue9Var.b()) != -1) {
                    int i4 = b2 - jo8Var.o0;
                    int i5 = jo8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < jo8Var.n) {
                            jo8Var.h0();
                        } else {
                            pl.v1(go8Var.getTextView());
                        }
                    } else {
                        ue9 L2 = jo8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof mo8) {
                                ((mo8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

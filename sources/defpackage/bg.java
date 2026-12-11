package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bg implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public bg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        zf9 zf9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ce ceVar = (ce) obj2;
                zf zfVar = (zf) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !ceVar.isShowing()) {
                    return false;
                }
                zfVar.p(ceVar, 0);
                return true;
            case 1:
                sk1 sk1Var = (sk1) obj2;
                cab cabVar = (cab) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                yj1 yj1Var = new yj1(sk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = yj1Var;
                sk1Var.G0.setLoading(true);
                twoStepVerificationActivity.y0(new zj1(sk1Var, cabVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                s82 s82Var = (s82) obj;
                v82 v82Var = (v82) ((t82) obj2).e;
                zwb zwbVar = v82Var.L;
                if (i != 5) {
                    return false;
                }
                View G = zwbVar.G(s82Var);
                if (G != null) {
                    zf9Var = zwbVar.U(G);
                }
                if (zf9Var != null && (b = zf9Var.b()) != -1) {
                    int i2 = b - v82Var.F0;
                    int i3 = v82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < v82Var.V) {
                            v82Var.c0();
                        } else {
                            v82Var.d.j(s82Var.getTextView());
                        }
                    } else {
                        zf9 L = zwbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof qp8) {
                                ((qp8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                kp8 kp8Var = (kp8) obj;
                np8 np8Var = ((lp8) obj2).d;
                if (i != 5) {
                    return false;
                }
                zwb zwbVar2 = np8Var.c;
                View G2 = zwbVar2.G(kp8Var);
                if (G2 != null) {
                    zf9Var = zwbVar2.U(G2);
                }
                if (zf9Var != null && (b2 = zf9Var.b()) != -1) {
                    int i4 = b2 - np8Var.o0;
                    int i5 = np8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < np8Var.n) {
                            np8Var.i0();
                        } else {
                            am.w1(kp8Var.getTextView());
                        }
                    } else {
                        zf9 L2 = np8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof qp8) {
                                ((qp8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

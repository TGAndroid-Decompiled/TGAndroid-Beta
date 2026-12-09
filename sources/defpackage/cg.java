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
        ig9 ig9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                de deVar = (de) obj2;
                ag agVar = (ag) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !deVar.isShowing()) {
                    return false;
                }
                agVar.m(deVar, 0);
                return true;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                hab habVar = (hab) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = bk1Var;
                vk1Var.G0.setLoading(true);
                twoStepVerificationActivity.x0(new ck1(vk1Var, habVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                v82 v82Var = (v82) obj;
                x82 x82Var = (x82) ((a40) obj2).e;
                dxb dxbVar = x82Var.L;
                if (i != 5) {
                    return false;
                }
                View G = dxbVar.G(v82Var);
                if (G != null) {
                    ig9Var = dxbVar.U(G);
                }
                if (ig9Var != null && (b = ig9Var.b()) != -1) {
                    int i2 = b - x82Var.F0;
                    int i3 = x82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < x82Var.V) {
                            x82Var.c0();
                        } else {
                            x82Var.d.j(v82Var.getTextView());
                        }
                    } else {
                        ig9 L = dxbVar.L(b + 1);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof aq8) {
                                ((aq8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                up8 up8Var = (up8) obj;
                xp8 xp8Var = ((vp8) obj2).d;
                if (i != 5) {
                    return false;
                }
                dxb dxbVar2 = xp8Var.c;
                View G2 = dxbVar2.G(up8Var);
                if (G2 != null) {
                    ig9Var = dxbVar2.U(G2);
                }
                if (ig9Var != null && (b2 = ig9Var.b()) != -1) {
                    int i4 = b2 - xp8Var.o0;
                    int i5 = xp8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < xp8Var.n) {
                            xp8Var.h0();
                        } else {
                            bm.w1(up8Var.getTextView());
                        }
                    } else {
                        ig9 L2 = xp8Var.c.L(b2 + 1);
                        if (L2 != null) {
                            View view2 = L2.a;
                            if (view2 instanceof aq8) {
                                ((aq8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

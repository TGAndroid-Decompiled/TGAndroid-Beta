package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bh implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public bh(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        rc9 rc9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                bf bfVar = (bf) obj2;
                zg zgVar = (zg) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !bfVar.isShowing()) {
                    return false;
                }
                zgVar.q(bfVar, 0);
                return true;
            case 1:
                gk1 gk1Var = (gk1) obj2;
                t4b t4bVar = (t4b) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                oj1 oj1Var = new oj1(gk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = oj1Var;
                gk1Var.J0.setLoading(true);
                twoStepVerificationActivity.E0(new pj1(gk1Var, t4bVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                g72 g72Var = (g72) obj;
                i72 i72Var = (i72) ((st) obj2).e;
                pve pveVar = i72Var.O;
                if (i != 5) {
                    return false;
                }
                View I = pveVar.I(g72Var);
                if (I != null) {
                    rc9Var = pveVar.W(I);
                }
                if (rc9Var != null && (b = rc9Var.b()) != -1) {
                    int i2 = b - i72Var.I0;
                    int i3 = i72Var.e0;
                    if (i2 == i3 - 1) {
                        if (i3 < i72Var.b0) {
                            i72Var.c0();
                        } else {
                            i72Var.d.j(g72Var.getTextView());
                        }
                    } else {
                        rc9 N = pveVar.N(b + 1);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof in8) {
                                ((in8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                dn8 dn8Var = (dn8) obj;
                fn8 fn8Var = (fn8) ((st) obj2).e;
                if (i != 5) {
                    return false;
                }
                pve pveVar2 = fn8Var.c;
                View I2 = pveVar2.I(dn8Var);
                if (I2 != null) {
                    rc9Var = pveVar2.W(I2);
                }
                if (rc9Var != null && (b2 = rc9Var.b()) != -1) {
                    int i4 = b2 - fn8Var.r0;
                    int i5 = fn8Var.H;
                    if (i4 == i5 - 1) {
                        if (i5 < fn8Var.n) {
                            fn8Var.o0();
                        } else {
                            pm.x1(dn8Var.getTextView());
                        }
                    } else {
                        rc9 N2 = fn8Var.c.N(b2 + 1);
                        if (N2 != null) {
                            View view2 = N2.a;
                            if (view2 instanceof in8) {
                                ((in8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

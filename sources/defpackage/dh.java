package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dh implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public dh(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int b;
        int b2;
        byte b3 = this.a;
        vo9 vo9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ef efVar = (ef) obj2;
                bh bhVar = (bh) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !efVar.isShowing()) {
                    return false;
                }
                bhVar.y(efVar, 0);
                return true;
            case 1:
                nm1 nm1Var = (nm1) obj2;
                mkb mkbVar = (mkb) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ul1 ul1Var = new ul1(nm1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = ul1Var;
                nm1Var.J0.setLoading(true);
                twoStepVerificationActivity.F0(new vl1(nm1Var, mkbVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                qa2 qa2Var = (qa2) obj;
                ta2 ta2Var = (ta2) ((ra2) obj2).e;
                t7c t7cVar = ta2Var.O;
                if (i != 5) {
                    return false;
                }
                View I = t7cVar.I(qa2Var);
                if (I != null) {
                    vo9Var = t7cVar.W(I);
                }
                if (vo9Var != null && (b = vo9Var.b()) != -1) {
                    int i2 = b - ta2Var.I0;
                    int i3 = ta2Var.e0;
                    if (i2 == i3 - 1) {
                        if (i3 < ta2Var.b0) {
                            ta2Var.c0();
                        } else {
                            ta2Var.d.j(qa2Var.getTextView());
                        }
                    } else {
                        vo9 N = t7cVar.N(b + 1);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof ay8) {
                                ((ay8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                ux8 ux8Var = (ux8) obj;
                xx8 xx8Var = ((vx8) obj2).d;
                if (i != 5) {
                    return false;
                }
                t7c t7cVar2 = xx8Var.c;
                View I2 = t7cVar2.I(ux8Var);
                if (I2 != null) {
                    vo9Var = t7cVar2.W(I2);
                }
                if (vo9Var != null && (b2 = vo9Var.b()) != -1) {
                    int i4 = b2 - xx8Var.r0;
                    int i5 = xx8Var.H;
                    if (i4 == i5 - 1) {
                        if (i5 < xx8Var.n) {
                            xx8Var.o0();
                        } else {
                            cn.x1(ux8Var.getTextView());
                        }
                    } else {
                        vo9 N2 = xx8Var.c.N(b2 + 1);
                        if (N2 != null) {
                            View view2 = N2.a;
                            if (view2 instanceof ay8) {
                                ((ay8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

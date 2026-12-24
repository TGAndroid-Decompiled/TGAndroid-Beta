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
        vp9 vp9Var = null;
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
                pm1 pm1Var = (pm1) obj2;
                llb llbVar = (llb) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                wl1 wl1Var = new wl1(pm1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = wl1Var;
                pm1Var.J0.setLoading(true);
                twoStepVerificationActivity.F0(new xl1(pm1Var, llbVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                sa2 sa2Var = (sa2) obj;
                va2 va2Var = (va2) ((ta2) obj2).e;
                b9c b9cVar = va2Var.O;
                if (i != 5) {
                    return false;
                }
                View I = b9cVar.I(sa2Var);
                if (I != null) {
                    vp9Var = b9cVar.W(I);
                }
                if (vp9Var != null && (b = vp9Var.b()) != -1) {
                    int i2 = b - va2Var.I0;
                    int i3 = va2Var.e0;
                    if (i2 == i3 - 1) {
                        if (i3 < va2Var.b0) {
                            va2Var.c0();
                        } else {
                            va2Var.d.j(sa2Var.getTextView());
                        }
                    } else {
                        vp9 N = b9cVar.N(b + 1);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof az8) {
                                ((az8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                uy8 uy8Var = (uy8) obj;
                xy8 xy8Var = ((vy8) obj2).d;
                if (i != 5) {
                    return false;
                }
                b9c b9cVar2 = xy8Var.c;
                View I2 = b9cVar2.I(uy8Var);
                if (I2 != null) {
                    vp9Var = b9cVar2.W(I2);
                }
                if (vp9Var != null && (b2 = vp9Var.b()) != -1) {
                    int i4 = b2 - xy8Var.r0;
                    int i5 = xy8Var.H;
                    if (i4 == i5 - 1) {
                        if (i5 < xy8Var.n) {
                            xy8Var.o0();
                        } else {
                            cn.x1(uy8Var.getTextView());
                        }
                    } else {
                        vp9 N2 = xy8Var.c.N(b2 + 1);
                        if (N2 != null) {
                            View view2 = N2.a;
                            if (view2 instanceof az8) {
                                ((az8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

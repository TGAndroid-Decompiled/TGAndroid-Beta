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
        fh9 fh9Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                de deVar = (de) obj2;
                ag agVar = (ag) obj;
                if ((i != 6 && keyEvent.getKeyCode() != 66) || !deVar.isShowing()) {
                    return false;
                }
                agVar.o(deVar, 0);
                return true;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                tbb tbbVar = (tbb) obj;
                if (i != 5) {
                    return false;
                }
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, (byte) 1);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = bk1Var;
                vk1Var.G0.setLoading(true);
                twoStepVerificationActivity.y0(new ck1(vk1Var, tbbVar, twoStepVerificationActivity, (byte) 1));
                return true;
            case 2:
                s82 s82Var = (s82) obj;
                v82 v82Var = (v82) ((t82) obj2).e;
                uyb uybVar = v82Var.L;
                if (i != 5) {
                    return false;
                }
                View H = uybVar.H(s82Var);
                if (H != null) {
                    fh9Var = uybVar.V(H);
                }
                if (fh9Var != null && (b = fh9Var.b()) != -1) {
                    int i2 = b - v82Var.F0;
                    int i3 = v82Var.b0;
                    if (i2 == i3 - 1) {
                        if (i3 < v82Var.V) {
                            v82Var.d0();
                        } else {
                            v82Var.d.j(s82Var.getTextView());
                        }
                    } else {
                        fh9 M = uybVar.M(b + 1);
                        if (M != null) {
                            View view = M.a;
                            if (view instanceof uq8) {
                                ((uq8) view).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
            default:
                oq8 oq8Var = (oq8) obj;
                rq8 rq8Var = ((pq8) obj2).d;
                if (i != 5) {
                    return false;
                }
                uyb uybVar2 = rq8Var.c;
                View H2 = uybVar2.H(oq8Var);
                if (H2 != null) {
                    fh9Var = uybVar2.V(H2);
                }
                if (fh9Var != null && (b2 = fh9Var.b()) != -1) {
                    int i4 = b2 - rq8Var.o0;
                    int i5 = rq8Var.E;
                    if (i4 == i5 - 1) {
                        if (i5 < rq8Var.n) {
                            rq8Var.i0();
                        } else {
                            bm.w1(oq8Var.getTextView());
                        }
                    } else {
                        fh9 M2 = rq8Var.c.M(b2 + 1);
                        if (M2 != null) {
                            View view2 = M2.a;
                            if (view2 instanceof uq8) {
                                ((uq8) view2).getTextView().requestFocus();
                            }
                        }
                    }
                }
                return true;
        }
    }
}

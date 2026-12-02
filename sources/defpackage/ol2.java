package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class ol2 extends em2 {
    public final int i2;
    public final int j2;
    public final ql2 k2;

    public ol2(ql2 ql2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = ql2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new nva(this, em2.e2);
        this.S1 = new nva(this, em2.f2);
        this.T1 = new nva(this, em2.g2);
        this.U1 = new nva(this, em2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        vub.X(this, xtb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new b7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            ql2 ql2Var = this.k2;
            int length = ql2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = ql2Var.f[i].length();
                        em2[] em2VarArr = ql2Var.f;
                        if (length2 == 1) {
                            em2VarArr[i].F();
                            ql2Var.f[i].setText("");
                            return true;
                        } else if (em2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            em2 em2Var = ql2Var.f[i2];
                            em2Var.setSelection(em2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                em2[] em2VarArr2 = ql2Var.f;
                                if (i3 == i2) {
                                    em2VarArr2[i2].requestFocus();
                                } else {
                                    em2VarArr2[i3].clearFocus();
                                }
                            }
                            ql2Var.f[i2].F();
                            ql2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (ql2Var.f[i].getText() != null && num.equals(ql2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                ql2Var.a();
                                return true;
                            }
                            ql2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (ql2Var.f[i].length() > 0) {
                            ql2Var.f[i].F();
                        }
                        ql2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

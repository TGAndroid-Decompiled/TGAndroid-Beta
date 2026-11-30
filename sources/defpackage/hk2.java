package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class hk2 extends xk2 {
    public final int i2;
    public final int j2;
    public final jk2 k2;

    public hk2(jk2 jk2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = jk2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new hsa(this, xk2.e2);
        this.S1 = new hsa(this, xk2.f2);
        this.T1 = new hsa(this, xk2.g2);
        this.U1 = new hsa(this, xk2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        nrb.X(this, pqb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new b7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            jk2 jk2Var = this.k2;
            int length = jk2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = jk2Var.f[i].length();
                        xk2[] xk2VarArr = jk2Var.f;
                        if (length2 == 1) {
                            xk2VarArr[i].E();
                            jk2Var.f[i].setText("");
                            return true;
                        } else if (xk2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            xk2 xk2Var = jk2Var.f[i2];
                            xk2Var.setSelection(xk2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                xk2[] xk2VarArr2 = jk2Var.f;
                                if (i3 == i2) {
                                    xk2VarArr2[i2].requestFocus();
                                } else {
                                    xk2VarArr2[i3].clearFocus();
                                }
                            }
                            jk2Var.f[i2].E();
                            jk2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (jk2Var.f[i].getText() != null && num.equals(jk2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                jk2Var.a();
                                return true;
                            }
                            jk2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (jk2Var.f[i].length() > 0) {
                            jk2Var.f[i].E();
                        }
                        jk2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

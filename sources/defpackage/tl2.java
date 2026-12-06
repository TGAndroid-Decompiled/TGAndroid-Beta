package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class tl2 extends jm2 {
    public final int i2;
    public final int j2;
    public final vl2 k2;

    public tl2(vl2 vl2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = vl2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new jxa(this, jm2.e2);
        this.S1 = new jxa(this, jm2.f2);
        this.T1 = new jxa(this, jm2.g2);
        this.U1 = new jxa(this, jm2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        qwb.X(this, svb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            vl2 vl2Var = this.k2;
            int length = vl2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = vl2Var.f[i].length();
                        jm2[] jm2VarArr = vl2Var.f;
                        if (length2 == 1) {
                            jm2VarArr[i].F();
                            vl2Var.f[i].setText("");
                            return true;
                        } else if (jm2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            jm2 jm2Var = vl2Var.f[i2];
                            jm2Var.setSelection(jm2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                jm2[] jm2VarArr2 = vl2Var.f;
                                if (i3 == i2) {
                                    jm2VarArr2[i2].requestFocus();
                                } else {
                                    jm2VarArr2[i3].clearFocus();
                                }
                            }
                            vl2Var.f[i2].F();
                            vl2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (vl2Var.f[i].getText() != null && num.equals(vl2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                vl2Var.a();
                                return true;
                            }
                            vl2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (vl2Var.f[i].length() > 0) {
                            vl2Var.f[i].F();
                        }
                        vl2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

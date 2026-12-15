package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class jm2 extends zm2 {
    public final int i2;
    public final int j2;
    public final lm2 k2;

    public jm2(lm2 lm2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = lm2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new jza(this, zm2.e2);
        this.S1 = new jza(this, zm2.f2);
        this.T1 = new jza(this, zm2.g2);
        this.U1 = new jza(this, zm2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        xyb.X(this, vxb.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 13));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            lm2 lm2Var = this.k2;
            int length = lm2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = lm2Var.f[i].length();
                        zm2[] zm2VarArr = lm2Var.f;
                        if (length2 == 1) {
                            zm2VarArr[i].F();
                            lm2Var.f[i].setText("");
                            return true;
                        } else if (zm2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            zm2 zm2Var = lm2Var.f[i2];
                            zm2Var.setSelection(zm2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                zm2[] zm2VarArr2 = lm2Var.f;
                                if (i3 == i2) {
                                    zm2VarArr2[i2].requestFocus();
                                } else {
                                    zm2VarArr2[i3].clearFocus();
                                }
                            }
                            lm2Var.f[i2].F();
                            lm2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (lm2Var.f[i].getText() != null && num.equals(lm2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                lm2Var.a();
                                return true;
                            }
                            lm2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (lm2Var.f[i].length() > 0) {
                            lm2Var.f[i].F();
                        }
                        lm2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class pl2 extends fm2 {
    public final int i2;
    public final int j2;
    public final rl2 k2;

    public pl2(rl2 rl2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = rl2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new nva(this, fm2.e2);
        this.S1 = new nva(this, fm2.f2);
        this.T1 = new nva(this, fm2.g2);
        this.U1 = new nva(this, fm2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        uub.X(this, wtb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new b7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            rl2 rl2Var = this.k2;
            int length = rl2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = rl2Var.f[i].length();
                        fm2[] fm2VarArr = rl2Var.f;
                        if (length2 == 1) {
                            fm2VarArr[i].F();
                            rl2Var.f[i].setText("");
                            return true;
                        } else if (fm2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            fm2 fm2Var = rl2Var.f[i2];
                            fm2Var.setSelection(fm2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                fm2[] fm2VarArr2 = rl2Var.f;
                                if (i3 == i2) {
                                    fm2VarArr2[i2].requestFocus();
                                } else {
                                    fm2VarArr2[i3].clearFocus();
                                }
                            }
                            rl2Var.f[i2].F();
                            rl2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (rl2Var.f[i].getText() != null && num.equals(rl2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                rl2Var.a();
                                return true;
                            }
                            rl2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (rl2Var.f[i].length() > 0) {
                            rl2Var.f[i].F();
                        }
                        rl2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

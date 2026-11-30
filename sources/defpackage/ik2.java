package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class ik2 extends yk2 {
    public final int i2;
    public final int j2;
    public final kk2 k2;

    public ik2(kk2 kk2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = kk2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new pta(this, yk2.e2);
        this.S1 = new pta(this, yk2.f2);
        this.T1 = new pta(this, yk2.g2);
        this.U1 = new pta(this, yk2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        vsb.X(this, xrb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new b7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            kk2 kk2Var = this.k2;
            int length = kk2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = kk2Var.f[i].length();
                        yk2[] yk2VarArr = kk2Var.f;
                        if (length2 == 1) {
                            yk2VarArr[i].E();
                            kk2Var.f[i].setText("");
                            return true;
                        } else if (yk2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            yk2 yk2Var = kk2Var.f[i2];
                            yk2Var.setSelection(yk2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                yk2[] yk2VarArr2 = kk2Var.f;
                                if (i3 == i2) {
                                    yk2VarArr2[i2].requestFocus();
                                } else {
                                    yk2VarArr2[i3].clearFocus();
                                }
                            }
                            kk2Var.f[i2].E();
                            kk2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (kk2Var.f[i].getText() != null && num.equals(kk2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                kk2Var.a();
                                return true;
                            }
                            kk2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (kk2Var.f[i].length() > 0) {
                            kk2Var.f[i].E();
                        }
                        kk2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

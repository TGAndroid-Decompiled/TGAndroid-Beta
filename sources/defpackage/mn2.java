package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class mn2 extends co2 {
    public final int l2;
    public final int m2;
    public final on2 n2;

    public mn2(on2 on2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = on2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new j7b(this, co2.h2);
        this.V1 = new j7b(this, co2.i2);
        this.W1 = new j7b(this, co2.j2);
        this.X1 = new j7b(this, co2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        m7c.X(this, j6c.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 13));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            on2 on2Var = this.n2;
            int length = on2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = on2Var.f[i].length();
                        co2[] co2VarArr = on2Var.f;
                        if (length2 == 1) {
                            co2VarArr[i].F();
                            on2Var.f[i].setText("");
                            return true;
                        } else if (co2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            co2 co2Var = on2Var.f[i2];
                            co2Var.setSelection(co2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                co2[] co2VarArr2 = on2Var.f;
                                if (i3 == i2) {
                                    co2VarArr2[i2].requestFocus();
                                } else {
                                    co2VarArr2[i3].clearFocus();
                                }
                            }
                            on2Var.f[i2].F();
                            on2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (on2Var.f[i].getText() != null && num.equals(on2Var.f[i].getText().toString())) {
                            if (i >= this.m2 - 1) {
                                on2Var.a();
                                return true;
                            }
                            on2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (on2Var.f[i].length() > 0) {
                            on2Var.f[i].F();
                        }
                        on2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

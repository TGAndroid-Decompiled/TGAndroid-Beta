package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class no2 extends cp2 {
    public final int l2;
    public final int m2;
    public final po2 n2;

    public no2(po2 po2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = po2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new h8b(this, cp2.h2);
        this.V1 = new h8b(this, cp2.i2);
        this.W1 = new h8b(this, cp2.j2);
        this.X1 = new h8b(this, cp2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        f8c.X(this, d7c.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            po2 po2Var = this.n2;
            int length = po2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = po2Var.f[i].length();
                        cp2[] cp2VarArr = po2Var.f;
                        if (length2 == 1) {
                            cp2VarArr[i].F();
                            po2Var.f[i].setText("");
                            return true;
                        } else if (cp2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            cp2 cp2Var = po2Var.f[i2];
                            cp2Var.setSelection(cp2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                cp2[] cp2VarArr2 = po2Var.f;
                                if (i3 == i2) {
                                    cp2VarArr2[i2].requestFocus();
                                } else {
                                    cp2VarArr2[i3].clearFocus();
                                }
                            }
                            po2Var.f[i2].F();
                            po2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (po2Var.f[i].getText() != null && num.equals(po2Var.f[i].getText().toString())) {
                            if (i >= this.m2 - 1) {
                                po2Var.a();
                                return true;
                            }
                            po2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (po2Var.f[i].length() > 0) {
                            po2Var.f[i].F();
                        }
                        po2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

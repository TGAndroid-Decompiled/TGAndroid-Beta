package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class sl2 extends hm2 {
    public final int l2;
    public final int m2;
    public final ul2 n2;

    public sl2(ul2 ul2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = ul2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new xxa(this, hm2.h2);
        this.V1 = new xxa(this, hm2.i2);
        this.W1 = new xxa(this, hm2.j2);
        this.X1 = new xxa(this, hm2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        cke.X(this, aje.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new u(this, (byte) 17));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            ul2 ul2Var = this.n2;
            int length = ul2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = ul2Var.f[i].length();
                        hm2[] hm2VarArr = ul2Var.f;
                        if (length2 == 1) {
                            hm2VarArr[i].F();
                            ul2Var.f[i].setText("");
                            return true;
                        } else if (hm2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            hm2 hm2Var = ul2Var.f[i2];
                            hm2Var.setSelection(hm2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                hm2[] hm2VarArr2 = ul2Var.f;
                                if (i3 == i2) {
                                    hm2VarArr2[i2].requestFocus();
                                } else {
                                    hm2VarArr2[i3].clearFocus();
                                }
                            }
                            ul2Var.f[i2].F();
                            ul2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (ul2Var.f[i].getText() != null && num.equals(ul2Var.f[i].getText().toString())) {
                            if (i >= this.m2 - 1) {
                                ul2Var.a();
                                return true;
                            }
                            ul2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (ul2Var.f[i].length() > 0) {
                            ul2Var.f[i].F();
                        }
                        ul2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

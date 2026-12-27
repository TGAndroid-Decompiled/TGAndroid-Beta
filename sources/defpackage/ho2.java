package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class ho2 extends wo2 {
    public final int l2;
    public final int m2;
    public final jo2 n2;

    public ho2(jo2 jo2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = jo2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new z8b(this, wo2.h2);
        this.V1 = new z8b(this, wo2.i2);
        this.W1 = new z8b(this, wo2.j2);
        this.X1 = new z8b(this, wo2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        qsd.X(this, ord.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            jo2 jo2Var = this.n2;
            int length = jo2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = jo2Var.f[i].length();
                        wo2[] wo2VarArr = jo2Var.f;
                        if (length2 == 1) {
                            wo2VarArr[i].F();
                            jo2Var.f[i].setText("");
                            return true;
                        } else if (wo2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            wo2 wo2Var = jo2Var.f[i2];
                            wo2Var.setSelection(wo2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                wo2[] wo2VarArr2 = jo2Var.f;
                                if (i3 == i2) {
                                    wo2VarArr2[i2].requestFocus();
                                } else {
                                    wo2VarArr2[i3].clearFocus();
                                }
                            }
                            jo2Var.f[i2].F();
                            jo2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (jo2Var.f[i].getText() != null && num.equals(jo2Var.f[i].getText().toString())) {
                            if (i >= this.m2 - 1) {
                                jo2Var.a();
                                return true;
                            }
                            jo2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (jo2Var.f[i].length() > 0) {
                            jo2Var.f[i].F();
                        }
                        jo2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class po2 extends ep2 {
    public final int l2;
    public final int m2;
    public final ro2 n2;

    public po2(ro2 ro2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = ro2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new g9b(this, ep2.h2);
        this.V1 = new g9b(this, ep2.i2);
        this.W1 = new g9b(this, ep2.j2);
        this.X1 = new g9b(this, ep2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        n9c.X(this, l8c.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            ro2 ro2Var = this.n2;
            int length = ro2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = ro2Var.f[i].length();
                        ep2[] ep2VarArr = ro2Var.f;
                        if (length2 == 1) {
                            ep2VarArr[i].F();
                            ro2Var.f[i].setText("");
                            return true;
                        } else if (ep2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            ep2 ep2Var = ro2Var.f[i2];
                            ep2Var.setSelection(ep2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                ep2[] ep2VarArr2 = ro2Var.f;
                                if (i3 == i2) {
                                    ep2VarArr2[i2].requestFocus();
                                } else {
                                    ep2VarArr2[i3].clearFocus();
                                }
                            }
                            ro2Var.f[i2].F();
                            ro2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (ro2Var.f[i].getText() != null && num.equals(ro2Var.f[i].getText().toString())) {
                            if (i >= this.m2 - 1) {
                                ro2Var.a();
                                return true;
                            }
                            ro2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (ro2Var.f[i].length() > 0) {
                            ro2Var.f[i].F();
                        }
                        ro2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class bl2 extends rl2 {
    public final int i2;
    public final int j2;
    public final dl2 k2;

    public bl2(dl2 dl2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = dl2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new tua(this, rl2.e2);
        this.S1 = new tua(this, rl2.f2);
        this.T1 = new tua(this, rl2.g2);
        this.U1 = new tua(this, rl2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        aub.X(this, ctb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new b7(this, (byte) 14));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            dl2 dl2Var = this.k2;
            int length = dl2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = dl2Var.f[i].length();
                        rl2[] rl2VarArr = dl2Var.f;
                        if (length2 == 1) {
                            rl2VarArr[i].E();
                            dl2Var.f[i].setText("");
                            return true;
                        } else if (rl2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            rl2 rl2Var = dl2Var.f[i2];
                            rl2Var.setSelection(rl2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                rl2[] rl2VarArr2 = dl2Var.f;
                                if (i3 == i2) {
                                    rl2VarArr2[i2].requestFocus();
                                } else {
                                    rl2VarArr2[i3].clearFocus();
                                }
                            }
                            dl2Var.f[i2].E();
                            dl2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (dl2Var.f[i].getText() != null && num.equals(dl2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                dl2Var.a();
                                return true;
                            }
                            dl2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (dl2Var.f[i].length() > 0) {
                            dl2Var.f[i].E();
                        }
                        dl2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}

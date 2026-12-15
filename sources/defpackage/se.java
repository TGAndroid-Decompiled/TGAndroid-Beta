package defpackage;

import j$.time.YearMonth;
public final class se implements Runnable {
    public final ry7 a;
    public final int b;
    public final ry7 c;
    public final ry7 d;
    public final int e;
    public final int f;
    public final int h;

    public se(ry7 ry7Var, int i, ry7 ry7Var2, ry7 ry7Var3, int i2, int i3, int i4) {
        this.a = ry7Var;
        this.b = i;
        this.c = ry7Var2;
        this.d = ry7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        ry7 ry7Var = this.a;
        int value = ry7Var.getValue();
        int i = this.b;
        ry7 ry7Var2 = this.c;
        ry7 ry7Var3 = this.d;
        if (value == i) {
            ry7Var2.setMinValue(1);
            try {
                ry7Var2.setMaxValue(YearMonth.of(2024, ry7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                cg4.g(e, true);
                ry7Var2.setMaxValue(31);
            }
            ry7Var3.setMinValue(0);
            ry7Var3.setMaxValue(11);
        } else if (ry7Var.getValue() == this.e) {
            ry7Var3.setMinValue(0);
            int i2 = this.f;
            ry7Var3.setMaxValue(i2);
            if (ry7Var3.getValue() == i2) {
                ry7Var2.setMinValue(1);
                ry7Var2.setMaxValue(this.h);
                return;
            }
            ry7Var2.setMinValue(1);
            try {
                ry7Var2.setMaxValue(YearMonth.of(ry7Var.getValue(), ry7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                cg4.g(e2, true);
                ry7Var2.setMaxValue(31);
            }
        } else {
            ry7Var2.setMinValue(1);
            try {
                ry7Var2.setMaxValue(YearMonth.of(ry7Var.getValue(), ry7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                cg4.g(e3, true);
                ry7Var2.setMaxValue(31);
            }
            ry7Var3.setMinValue(0);
            ry7Var3.setMaxValue(11);
        }
    }
}

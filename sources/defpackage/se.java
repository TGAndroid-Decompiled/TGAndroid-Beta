package defpackage;

import j$.time.YearMonth;
public final class se implements Runnable {
    public final by7 a;
    public final int b;
    public final by7 c;
    public final by7 d;
    public final int e;
    public final int f;
    public final int h;

    public se(by7 by7Var, int i, by7 by7Var2, by7 by7Var3, int i2, int i3, int i4) {
        this.a = by7Var;
        this.b = i;
        this.c = by7Var2;
        this.d = by7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        by7 by7Var = this.a;
        int value = by7Var.getValue();
        int i = this.b;
        by7 by7Var2 = this.c;
        by7 by7Var3 = this.d;
        if (value == i) {
            by7Var2.setMinValue(1);
            try {
                by7Var2.setMaxValue(YearMonth.of(2024, by7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                mf4.g(e, true);
                by7Var2.setMaxValue(31);
            }
            by7Var3.setMinValue(0);
            by7Var3.setMaxValue(11);
        } else if (by7Var.getValue() == this.e) {
            by7Var3.setMinValue(0);
            int i2 = this.f;
            by7Var3.setMaxValue(i2);
            if (by7Var3.getValue() == i2) {
                by7Var2.setMinValue(1);
                by7Var2.setMaxValue(this.h);
                return;
            }
            by7Var2.setMinValue(1);
            try {
                by7Var2.setMaxValue(YearMonth.of(by7Var.getValue(), by7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                mf4.g(e2, true);
                by7Var2.setMaxValue(31);
            }
        } else {
            by7Var2.setMinValue(1);
            try {
                by7Var2.setMaxValue(YearMonth.of(by7Var.getValue(), by7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                mf4.g(e3, true);
                by7Var2.setMaxValue(31);
            }
            by7Var3.setMinValue(0);
            by7Var3.setMaxValue(11);
        }
    }
}

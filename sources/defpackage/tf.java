package defpackage;

import j$.time.YearMonth;
public final class tf implements Runnable {
    public final c68 a;
    public final int b;
    public final c68 c;
    public final c68 d;
    public final int e;
    public final int f;
    public final int h;

    public tf(c68 c68Var, int i, c68 c68Var2, c68 c68Var3, int i2, int i3, int i4) {
        this.a = c68Var;
        this.b = i;
        this.c = c68Var2;
        this.d = c68Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        c68 c68Var = this.a;
        int value = c68Var.getValue();
        int i = this.b;
        c68 c68Var2 = this.c;
        c68 c68Var3 = this.d;
        if (value == i) {
            c68Var2.setMinValue(1);
            try {
                c68Var2.setMaxValue(YearMonth.of(2024, c68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                mk4.g(e, true);
                c68Var2.setMaxValue(31);
            }
            c68Var3.setMinValue(0);
            c68Var3.setMaxValue(11);
        } else if (c68Var.getValue() == this.e) {
            c68Var3.setMinValue(0);
            int i2 = this.f;
            c68Var3.setMaxValue(i2);
            if (c68Var3.getValue() == i2) {
                c68Var2.setMinValue(1);
                c68Var2.setMaxValue(this.h);
                return;
            }
            c68Var2.setMinValue(1);
            try {
                c68Var2.setMaxValue(YearMonth.of(c68Var.getValue(), c68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                mk4.g(e2, true);
                c68Var2.setMaxValue(31);
            }
        } else {
            c68Var2.setMinValue(1);
            try {
                c68Var2.setMaxValue(YearMonth.of(c68Var.getValue(), c68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                mk4.g(e3, true);
                c68Var2.setMaxValue(31);
            }
            c68Var3.setMinValue(0);
            c68Var3.setMaxValue(11);
        }
    }
}

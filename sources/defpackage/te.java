package defpackage;

import j$.time.YearMonth;
public final class te implements Runnable {
    public final s48 a;
    public final int b;
    public final s48 c;
    public final s48 d;
    public final int e;
    public final int f;
    public final int h;

    public te(s48 s48Var, int i, s48 s48Var2, s48 s48Var3, int i2, int i3, int i4) {
        this.a = s48Var;
        this.b = i;
        this.c = s48Var2;
        this.d = s48Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        s48 s48Var = this.a;
        int value = s48Var.getValue();
        int i = this.b;
        s48 s48Var2 = this.c;
        s48 s48Var3 = this.d;
        if (value == i) {
            s48Var2.setMinValue(1);
            try {
                s48Var2.setMaxValue(YearMonth.of(2024, s48Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                pj4.g(e, true);
                s48Var2.setMaxValue(31);
            }
            s48Var3.setMinValue(0);
            s48Var3.setMaxValue(11);
        } else if (s48Var.getValue() == this.e) {
            s48Var3.setMinValue(0);
            int i2 = this.f;
            s48Var3.setMaxValue(i2);
            if (s48Var3.getValue() == i2) {
                s48Var2.setMinValue(1);
                s48Var2.setMaxValue(this.h);
                return;
            }
            s48Var2.setMinValue(1);
            try {
                s48Var2.setMaxValue(YearMonth.of(s48Var.getValue(), s48Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                pj4.g(e2, true);
                s48Var2.setMaxValue(31);
            }
        } else {
            s48Var2.setMinValue(1);
            try {
                s48Var2.setMaxValue(YearMonth.of(s48Var.getValue(), s48Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                pj4.g(e3, true);
                s48Var2.setMaxValue(31);
            }
            s48Var3.setMinValue(0);
            s48Var3.setMaxValue(11);
        }
    }
}

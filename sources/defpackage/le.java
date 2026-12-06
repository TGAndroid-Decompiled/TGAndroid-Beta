package defpackage;

import j$.time.YearMonth;
public final class le implements Runnable {
    public final ww7 a;
    public final int b;
    public final ww7 c;
    public final ww7 d;
    public final int e;
    public final int f;
    public final int h;

    public le(ww7 ww7Var, int i, ww7 ww7Var2, ww7 ww7Var3, int i2, int i3, int i4) {
        this.a = ww7Var;
        this.b = i;
        this.c = ww7Var2;
        this.d = ww7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        ww7 ww7Var = this.a;
        int value = ww7Var.getValue();
        int i = this.b;
        ww7 ww7Var2 = this.c;
        ww7 ww7Var3 = this.d;
        if (value == i) {
            ww7Var2.setMinValue(1);
            try {
                ww7Var2.setMaxValue(YearMonth.of(2024, ww7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                if4.g(e, true);
                ww7Var2.setMaxValue(31);
            }
            ww7Var3.setMinValue(0);
            ww7Var3.setMaxValue(11);
        } else if (ww7Var.getValue() == this.e) {
            ww7Var3.setMinValue(0);
            int i2 = this.f;
            ww7Var3.setMaxValue(i2);
            if (ww7Var3.getValue() == i2) {
                ww7Var2.setMinValue(1);
                ww7Var2.setMaxValue(this.h);
                return;
            }
            ww7Var2.setMinValue(1);
            try {
                ww7Var2.setMaxValue(YearMonth.of(ww7Var.getValue(), ww7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                if4.g(e2, true);
                ww7Var2.setMaxValue(31);
            }
        } else {
            ww7Var2.setMinValue(1);
            try {
                ww7Var2.setMaxValue(YearMonth.of(ww7Var.getValue(), ww7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                if4.g(e3, true);
                ww7Var2.setMaxValue(31);
            }
            ww7Var3.setMinValue(0);
            ww7Var3.setMaxValue(11);
        }
    }
}

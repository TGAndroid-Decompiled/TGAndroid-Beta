package defpackage;

import j$.time.YearMonth;
public final class uf implements Runnable {
    public final h68 a;
    public final int b;
    public final h68 c;
    public final h68 d;
    public final int e;
    public final int f;
    public final int h;

    public uf(h68 h68Var, int i, h68 h68Var2, h68 h68Var3, int i2, int i3, int i4) {
        this.a = h68Var;
        this.b = i;
        this.c = h68Var2;
        this.d = h68Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        h68 h68Var = this.a;
        int value = h68Var.getValue();
        int i = this.b;
        h68 h68Var2 = this.c;
        h68 h68Var3 = this.d;
        if (value == i) {
            h68Var2.setMinValue(1);
            try {
                h68Var2.setMaxValue(YearMonth.of(2024, h68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                tk4.g(e, true);
                h68Var2.setMaxValue(31);
            }
            h68Var3.setMinValue(0);
            h68Var3.setMaxValue(11);
        } else if (h68Var.getValue() == this.e) {
            h68Var3.setMinValue(0);
            int i2 = this.f;
            h68Var3.setMaxValue(i2);
            if (h68Var3.getValue() == i2) {
                h68Var2.setMinValue(1);
                h68Var2.setMaxValue(this.h);
                return;
            }
            h68Var2.setMinValue(1);
            try {
                h68Var2.setMaxValue(YearMonth.of(h68Var.getValue(), h68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                tk4.g(e2, true);
                h68Var2.setMaxValue(31);
            }
        } else {
            h68Var2.setMinValue(1);
            try {
                h68Var2.setMaxValue(YearMonth.of(h68Var.getValue(), h68Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                tk4.g(e3, true);
                h68Var2.setMaxValue(31);
            }
            h68Var3.setMinValue(0);
            h68Var3.setMaxValue(11);
        }
    }
}

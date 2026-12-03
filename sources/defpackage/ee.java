package defpackage;

import j$.time.YearMonth;
public final class ee implements Runnable {
    public final ev7 a;
    public final int b;
    public final ev7 c;
    public final ev7 d;
    public final int e;
    public final int f;
    public final int h;

    public ee(ev7 ev7Var, int i, ev7 ev7Var2, ev7 ev7Var3, int i2, int i3, int i4) {
        this.a = ev7Var;
        this.b = i;
        this.c = ev7Var2;
        this.d = ev7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        ev7 ev7Var = this.a;
        int value = ev7Var.getValue();
        int i = this.b;
        ev7 ev7Var2 = this.c;
        ev7 ev7Var3 = this.d;
        if (value == i) {
            ev7Var2.setMinValue(1);
            try {
                ev7Var2.setMaxValue(YearMonth.of(2024, ev7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ue4.g(e, true);
                ev7Var2.setMaxValue(31);
            }
            ev7Var3.setMinValue(0);
            ev7Var3.setMaxValue(11);
        } else if (ev7Var.getValue() == this.e) {
            ev7Var3.setMinValue(0);
            int i2 = this.f;
            ev7Var3.setMaxValue(i2);
            if (ev7Var3.getValue() == i2) {
                ev7Var2.setMinValue(1);
                ev7Var2.setMaxValue(this.h);
                return;
            }
            ev7Var2.setMinValue(1);
            try {
                ev7Var2.setMaxValue(YearMonth.of(ev7Var.getValue(), ev7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ue4.g(e2, true);
                ev7Var2.setMaxValue(31);
            }
        } else {
            ev7Var2.setMinValue(1);
            try {
                ev7Var2.setMaxValue(YearMonth.of(ev7Var.getValue(), ev7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                ue4.g(e3, true);
                ev7Var2.setMaxValue(31);
            }
            ev7Var3.setMinValue(0);
            ev7Var3.setMaxValue(11);
        }
    }
}

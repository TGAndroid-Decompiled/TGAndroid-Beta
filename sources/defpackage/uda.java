package defpackage;
public final class uda {
    public final tea a;
    public final tea b;

    public uda(tea teaVar, tea teaVar2) {
        teaVar.getClass();
        teaVar2.getClass();
        this.a = teaVar;
        this.b = teaVar2;
    }

    public final double a() {
        Double d = this.a.d();
        if (d != null) {
            double doubleValue = d.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double d2 = this.b.d();
        if (d2 != null) {
            double doubleValue2 = d2.doubleValue();
            if (0.0d <= doubleValue2 && doubleValue2 <= 1.0d) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    public final java.lang.Object b(defpackage.gy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uda.b(gy2):java.lang.Object");
    }
}

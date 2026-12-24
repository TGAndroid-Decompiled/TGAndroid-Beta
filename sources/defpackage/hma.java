package defpackage;
public final class hma {
    public final ina a;
    public final ina b;

    public hma(ina inaVar, ina inaVar2) {
        inaVar.getClass();
        inaVar2.getClass();
        this.a = inaVar;
        this.b = inaVar2;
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

    public final java.lang.Object b(defpackage.oz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hma.b(oz2):java.lang.Object");
    }
}

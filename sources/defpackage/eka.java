package defpackage;
public final class eka {
    public final dla a;
    public final dla b;

    public eka(dla dlaVar, dla dlaVar2) {
        dlaVar.getClass();
        dlaVar2.getClass();
        this.a = dlaVar;
        this.b = dlaVar2;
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

    public final java.lang.Object b(defpackage.rz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eka.b(rz2):java.lang.Object");
    }
}

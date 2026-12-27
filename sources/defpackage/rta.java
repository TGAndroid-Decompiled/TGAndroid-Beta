package defpackage;
public final class rta {
    public final qua a;
    public final qua b;

    public rta(qua quaVar, qua quaVar2) {
        quaVar.getClass();
        quaVar2.getClass();
        this.a = quaVar;
        this.b = quaVar2;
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

    public final java.lang.Object b(defpackage.q13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rta.b(q13):java.lang.Object");
    }
}

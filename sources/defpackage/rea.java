package defpackage;
public final class rea {
    public final qfa a;
    public final qfa b;

    public rea(qfa qfaVar, qfa qfaVar2) {
        qfaVar.getClass();
        qfaVar2.getClass();
        this.a = qfaVar;
        this.b = qfaVar2;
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

    public final java.lang.Object b(defpackage.ix2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rea.b(ix2):java.lang.Object");
    }
}

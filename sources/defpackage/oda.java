package defpackage;
public final class oda {
    public final nea a;
    public final nea b;

    public oda(nea neaVar, nea neaVar2) {
        neaVar.getClass();
        neaVar2.getClass();
        this.a = neaVar;
        this.b = neaVar2;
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

    public final java.lang.Object b(defpackage.jx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oda.b(jx2):java.lang.Object");
    }
}

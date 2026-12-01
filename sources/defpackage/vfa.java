package defpackage;
public final class vfa {
    public final uga a;
    public final uga b;

    public vfa(uga ugaVar, uga ugaVar2) {
        ugaVar.getClass();
        ugaVar2.getClass();
        this.a = ugaVar;
        this.b = ugaVar2;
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

    public final java.lang.Object b(defpackage.ey2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.b(ey2):java.lang.Object");
    }
}

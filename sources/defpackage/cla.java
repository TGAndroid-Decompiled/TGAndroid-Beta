package defpackage;
public final class cla {
    public final bma a;
    public final bma b;

    public cla(bma bmaVar, bma bmaVar2) {
        bmaVar.getClass();
        bmaVar2.getClass();
        this.a = bmaVar;
        this.b = bmaVar2;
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

    public final java.lang.Object b(defpackage.xy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cla.b(xy2):java.lang.Object");
    }
}

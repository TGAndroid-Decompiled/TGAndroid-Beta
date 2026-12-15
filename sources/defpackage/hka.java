package defpackage;
public final class hka {
    public final gla a;
    public final gla b;

    public hka(gla glaVar, gla glaVar2) {
        glaVar.getClass();
        glaVar2.getClass();
        this.a = glaVar;
        this.b = glaVar2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hka.b(rz2):java.lang.Object");
    }
}

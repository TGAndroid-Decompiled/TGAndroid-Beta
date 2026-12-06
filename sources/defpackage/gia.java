package defpackage;
public final class gia {
    public final fja a;
    public final fja b;

    public gia(fja fjaVar, fja fjaVar2) {
        fjaVar.getClass();
        fjaVar2.getClass();
        this.a = fjaVar;
        this.b = fjaVar2;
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

    public final java.lang.Object b(defpackage.cz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gia.b(cz2):java.lang.Object");
    }
}

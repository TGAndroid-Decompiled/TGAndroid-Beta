package defpackage;
public final class bja {
    public final aka a;
    public final aka b;

    public bja(aka akaVar, aka akaVar2) {
        akaVar.getClass();
        akaVar2.getClass();
        this.a = akaVar;
        this.b = akaVar2;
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

    public final java.lang.Object b(defpackage.hz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bja.b(hz2):java.lang.Object");
    }
}

package defpackage;
public final class uia {
    public final tja a;
    public final tja b;

    public uia(tja tjaVar, tja tjaVar2) {
        tjaVar.getClass();
        tjaVar2.getClass();
        this.a = tjaVar;
        this.b = tjaVar2;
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

    public final java.lang.Object b(defpackage.ez2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uia.b(ez2):java.lang.Object");
    }
}

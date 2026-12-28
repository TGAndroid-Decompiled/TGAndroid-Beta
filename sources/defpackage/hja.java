package defpackage;
public final class hja {
    public final gka a;
    public final gka b;

    public hja(gka gkaVar, gka gkaVar2) {
        gkaVar.getClass();
        gkaVar2.getClass();
        this.a = gkaVar;
        this.b = gkaVar2;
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

    public final java.lang.Object b(defpackage.vy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hja.b(vy2):java.lang.Object");
    }
}

package defpackage;
public final class gsa {
    public final hta a;
    public final hta b;

    public gsa(hta htaVar, hta htaVar2) {
        htaVar.getClass();
        htaVar2.getClass();
        this.a = htaVar;
        this.b = htaVar2;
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

    public final java.lang.Object b(defpackage.w03 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gsa.b(w03):java.lang.Object");
    }
}

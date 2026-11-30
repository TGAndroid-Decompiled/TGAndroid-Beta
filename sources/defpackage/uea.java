package defpackage;
public final class uea {
    public final tfa a;
    public final tfa b;

    public uea(tfa tfaVar, tfa tfaVar2) {
        tfaVar.getClass();
        tfaVar2.getClass();
        this.a = tfaVar;
        this.b = tfaVar2;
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

    public final java.lang.Object b(defpackage.lx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uea.b(lx2):java.lang.Object");
    }
}

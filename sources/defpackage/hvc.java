package defpackage;
public final class hvc implements Runnable {
    public final byte a;
    public final lvc b;

    public hvc(lvc lvcVar, byte b) {
        this.a = b;
        this.b = lvcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        lvc lvcVar = this.b;
        switch (b) {
            case 0:
                if (lvcVar.c == 3) {
                    if (!lvcVar.b.c()) {
                        lvcVar.i("draft gone", true);
                        return;
                    } else {
                        pl.f3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = lvcVar.W;
                if (lvcVar.c == 4) {
                    if (lvcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - lvcVar.Q) > 5.0E-4f || Math.abs(f2 - lvcVar.R) > 5.0E-4f || z != lvcVar.U) {
                            if (z && !lvcVar.U) {
                                lvcVar.S = lvcVar.Q;
                                lvcVar.T = lvcVar.R;
                            }
                            if (z != lvcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                if (z) {
                                    str = "drag";
                                } else {
                                    str = "release";
                                }
                                sb.append(str);
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(lvcVar.P);
                                sb.append(" frozen=");
                                if (lvcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                ef4.b(sb.toString());
                            }
                            lvcVar.Q = f;
                            lvcVar.R = f2;
                            lvcVar.U = z;
                            lvcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : lvcVar.g(lvcVar.b(), lvcVar.Q, lvcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = io9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(lvcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(lvcVar.n.length());
                                l.append(" chars");
                                ef4.b(l.toString());
                            }
                        }
                    }
                    pl.f3(this, 50L);
                    return;
                }
                return;
            default:
                if (lvcVar.c != 0) {
                    lvcVar.t();
                    if (lvcVar.c != 0) {
                        pl.f3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

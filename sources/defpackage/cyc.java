package defpackage;
public final class cyc implements Runnable {
    public final byte a;
    public final hyc b;

    public cyc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                if (hycVar.c == 3) {
                    if (!hycVar.b.c()) {
                        hycVar.j("draft gone", true);
                        return;
                    } else {
                        bm.g3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = hycVar.Z;
                if (hycVar.c == 4) {
                    if (hycVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - hycVar.T) > 5.0E-4f || Math.abs(f2 - hycVar.U) > 5.0E-4f || z != hycVar.X) {
                            if (z && !hycVar.X) {
                                hycVar.V = hycVar.T;
                                hycVar.W = hycVar.U;
                            }
                            if (z != hycVar.X) {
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
                                sb.append(hycVar.S);
                                sb.append(" frozen=");
                                if (hycVar.j0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                cg4.b(sb.toString());
                            }
                            hycVar.T = f;
                            hycVar.U = f2;
                            hycVar.X = z;
                            hycVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : hycVar.g(hycVar.b(), hycVar.T, hycVar.U)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = qs9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(hycVar.b().size());
                                l.append(" words cut, text ");
                                l.append(hycVar.n.length());
                                l.append(" chars");
                                cg4.b(l.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    return;
                }
                return;
            default:
                if (hycVar.c != 0) {
                    hycVar.v();
                    if (hycVar.c != 0) {
                        bm.g3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

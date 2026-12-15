package defpackage;
public final class ayc implements Runnable {
    public final byte a;
    public final fyc b;

    public ayc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                if (fycVar.c == 3) {
                    if (!fycVar.b.c()) {
                        fycVar.j("draft gone", true);
                        return;
                    } else {
                        bm.g3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = fycVar.Z;
                if (fycVar.c == 4) {
                    if (fycVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - fycVar.T) > 5.0E-4f || Math.abs(f2 - fycVar.U) > 5.0E-4f || z != fycVar.X) {
                            if (z && !fycVar.X) {
                                fycVar.V = fycVar.T;
                                fycVar.W = fycVar.U;
                            }
                            if (z != fycVar.X) {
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
                                sb.append(fycVar.S);
                                sb.append(" frozen=");
                                if (fycVar.j0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                bg4.b(sb.toString());
                            }
                            fycVar.T = f;
                            fycVar.U = f2;
                            fycVar.X = z;
                            fycVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : fycVar.g(fycVar.b(), fycVar.T, fycVar.U)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = ps9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(fycVar.b().size());
                                l.append(" words cut, text ");
                                l.append(fycVar.n.length());
                                l.append(" chars");
                                bg4.b(l.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    return;
                }
                return;
            default:
                if (fycVar.c != 0) {
                    fycVar.v();
                    if (fycVar.c != 0) {
                        bm.g3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

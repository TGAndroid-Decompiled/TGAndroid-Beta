package defpackage;
public final class ovc implements Runnable {
    public final byte a;
    public final svc b;

    public ovc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                if (svcVar.c == 3) {
                    if (!svcVar.b.c()) {
                        svcVar.k("draft gone", true);
                        return;
                    } else {
                        ul.f3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = svcVar.W;
                if (svcVar.c == 4) {
                    if (svcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - svcVar.Q) > 5.0E-4f || Math.abs(f2 - svcVar.R) > 5.0E-4f || z != svcVar.U) {
                            if (z && !svcVar.U) {
                                svcVar.S = svcVar.Q;
                                svcVar.T = svcVar.R;
                            }
                            if (z != svcVar.U) {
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
                                sb.append(svcVar.P);
                                sb.append(" frozen=");
                                if (svcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                if4.b(sb.toString());
                            }
                            svcVar.Q = f;
                            svcVar.R = f2;
                            svcVar.U = z;
                            svcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : svcVar.j(svcVar.b(), svcVar.Q, svcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = to9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(svcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(svcVar.n.length());
                                m.append(" chars");
                                if4.b(m.toString());
                            }
                        }
                    }
                    ul.f3(this, 50L);
                    return;
                }
                return;
            default:
                if (svcVar.c != 0) {
                    svcVar.t();
                    if (svcVar.c != 0) {
                        ul.f3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

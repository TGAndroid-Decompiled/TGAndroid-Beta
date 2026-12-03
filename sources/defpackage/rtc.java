package defpackage;
public final class rtc implements Runnable {
    public final byte a;
    public final vtc b;

    public rtc(vtc vtcVar, byte b) {
        this.a = b;
        this.b = vtcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        vtc vtcVar = this.b;
        switch (b) {
            case 0:
                if (vtcVar.c == 3) {
                    if (!vtcVar.b.c()) {
                        vtcVar.k("draft gone", true);
                        return;
                    } else {
                        ol.e3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = vtcVar.W;
                if (vtcVar.c == 4) {
                    if (vtcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - vtcVar.Q) > 5.0E-4f || Math.abs(f2 - vtcVar.R) > 5.0E-4f || z != vtcVar.U) {
                            if (z && !vtcVar.U) {
                                vtcVar.S = vtcVar.Q;
                                vtcVar.T = vtcVar.R;
                            }
                            if (z != vtcVar.U) {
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
                                sb.append(vtcVar.P);
                                sb.append(" frozen=");
                                if (vtcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                ue4.b(sb.toString());
                            }
                            vtcVar.Q = f;
                            vtcVar.R = f2;
                            vtcVar.U = z;
                            vtcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : vtcVar.j(vtcVar.b(), vtcVar.Q, vtcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = cn9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(vtcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(vtcVar.n.length());
                                m.append(" chars");
                                ue4.b(m.toString());
                            }
                        }
                    }
                    ol.e3(this, 50L);
                    return;
                }
                return;
            default:
                if (vtcVar.c != 0) {
                    vtcVar.t();
                    if (vtcVar.c != 0) {
                        ol.e3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

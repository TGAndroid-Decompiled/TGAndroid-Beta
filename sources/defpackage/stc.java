package defpackage;
public final class stc implements Runnable {
    public final byte a;
    public final wtc b;

    public stc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                if (wtcVar.c == 3) {
                    if (!wtcVar.b.c()) {
                        wtcVar.k("draft gone", true);
                        return;
                    } else {
                        ol.e3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = wtcVar.W;
                if (wtcVar.c == 4) {
                    if (wtcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - wtcVar.Q) > 5.0E-4f || Math.abs(f2 - wtcVar.R) > 5.0E-4f || z != wtcVar.U) {
                            if (z && !wtcVar.U) {
                                wtcVar.S = wtcVar.Q;
                                wtcVar.T = wtcVar.R;
                            }
                            if (z != wtcVar.U) {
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
                                sb.append(wtcVar.P);
                                sb.append(" frozen=");
                                if (wtcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                ve4.b(sb.toString());
                            }
                            wtcVar.Q = f;
                            wtcVar.R = f2;
                            wtcVar.U = z;
                            wtcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : wtcVar.j(wtcVar.b(), wtcVar.Q, wtcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = dn9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(wtcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(wtcVar.n.length());
                                m.append(" chars");
                                ve4.b(m.toString());
                            }
                        }
                    }
                    ol.e3(this, 50L);
                    return;
                }
                return;
            default:
                if (wtcVar.c != 0) {
                    wtcVar.t();
                    if (wtcVar.c != 0) {
                        ol.e3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

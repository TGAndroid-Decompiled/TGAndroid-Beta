package defpackage;
public final class pwf implements Runnable {
    public final byte a;
    public final vwf b;

    public pwf(vwf vwfVar, byte b) {
        this.a = b;
        this.b = vwfVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        vwf vwfVar = this.b;
        switch (b) {
            case 0:
                if (vwfVar.c == 3) {
                    if (!vwfVar.b.c()) {
                        vwfVar.j("draft gone", true);
                        return;
                    } else {
                        pm.i3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = vwfVar.c0;
                if (vwfVar.c == 4) {
                    if (vwfVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - vwfVar.W) > 5.0E-4f || Math.abs(f2 - vwfVar.X) > 5.0E-4f || z != vwfVar.a0) {
                            if (z && !vwfVar.a0) {
                                vwfVar.Y = vwfVar.W;
                                vwfVar.Z = vwfVar.X;
                            }
                            if (z != vwfVar.a0) {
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
                                sb.append(vwfVar.V);
                                sb.append(" frozen=");
                                if (vwfVar.m0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                qe4.b(sb.toString());
                            }
                            vwfVar.W = f;
                            vwfVar.X = f2;
                            vwfVar.a0 = z;
                            vwfVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : vwfVar.e(vwfVar.a(), vwfVar.W, vwfVar.X)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder n = loa.n(i, "VoiceLive: field: trim applied, ", " of ");
                                n.append(vwfVar.a().size());
                                n.append(" words cut, text ");
                                n.append(vwfVar.n.length());
                                n.append(" chars");
                                qe4.b(n.toString());
                            }
                        }
                    }
                    pm.i3(this, 50L);
                    return;
                }
                return;
            default:
                if (vwfVar.c != 0) {
                    vwfVar.v();
                    if (vwfVar.c != 0) {
                        pm.i3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

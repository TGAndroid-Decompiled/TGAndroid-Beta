package defpackage;
public final class eyc implements Runnable {
    public final byte a;
    public final jyc b;

    public eyc(jyc jycVar, byte b) {
        this.a = b;
        this.b = jycVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        jyc jycVar = this.b;
        switch (b) {
            case 0:
                if (jycVar.c == 3) {
                    if (!jycVar.b.c()) {
                        jycVar.j("draft gone", true);
                        return;
                    } else {
                        bm.g3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = jycVar.Z;
                if (jycVar.c == 4) {
                    if (jycVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - jycVar.T) > 5.0E-4f || Math.abs(f2 - jycVar.U) > 5.0E-4f || z != jycVar.X) {
                            if (z && !jycVar.X) {
                                jycVar.V = jycVar.T;
                                jycVar.W = jycVar.U;
                            }
                            if (z != jycVar.X) {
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
                                sb.append(jycVar.S);
                                sb.append(" frozen=");
                                if (jycVar.j0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                cg4.b(sb.toString());
                            }
                            jycVar.T = f;
                            jycVar.U = f2;
                            jycVar.X = z;
                            jycVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : jycVar.g(jycVar.b(), jycVar.T, jycVar.U)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = ss9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(jycVar.b().size());
                                l.append(" words cut, text ");
                                l.append(jycVar.n.length());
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
                if (jycVar.c != 0) {
                    jycVar.v();
                    if (jycVar.c != 0) {
                        bm.g3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

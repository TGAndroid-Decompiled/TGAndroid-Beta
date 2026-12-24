package defpackage;
public final class l1d implements Runnable {
    public final byte a;
    public final q1d b;

    public l1d(q1d q1dVar, byte b) {
        this.a = b;
        this.b = q1dVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        q1d q1dVar = this.b;
        switch (b) {
            case 0:
                if (q1dVar.c == 3) {
                    if (!q1dVar.b.c()) {
                        q1dVar.l("draft gone", true);
                        return;
                    } else {
                        bm.h3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = q1dVar.Z;
                if (q1dVar.c == 4) {
                    if (q1dVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - q1dVar.T) > 5.0E-4f || Math.abs(f2 - q1dVar.U) > 5.0E-4f || z != q1dVar.X) {
                            if (z && !q1dVar.X) {
                                q1dVar.V = q1dVar.T;
                                q1dVar.W = q1dVar.U;
                            }
                            if (z != q1dVar.X) {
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
                                sb.append(q1dVar.S);
                                sb.append(" frozen=");
                                if (q1dVar.j0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                zf4.b(sb.toString());
                            }
                            q1dVar.T = f;
                            q1dVar.U = f2;
                            q1dVar.X = z;
                            q1dVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : q1dVar.j(q1dVar.b(), q1dVar.T, q1dVar.U)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = nu9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(q1dVar.b().size());
                                m.append(" words cut, text ");
                                m.append(q1dVar.n.length());
                                m.append(" chars");
                                zf4.b(m.toString());
                            }
                        }
                    }
                    bm.h3(this, 50L);
                    return;
                }
                return;
            default:
                if (q1dVar.c != 0) {
                    q1dVar.v();
                    if (q1dVar.c != 0) {
                        bm.h3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

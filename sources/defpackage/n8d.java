package defpackage;
public final class n8d implements Runnable {
    public final byte a;
    public final s8d b;

    public n8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                if (s8dVar.c == 3) {
                    if (!s8dVar.b.c()) {
                        s8dVar.j("draft gone", true);
                        return;
                    } else {
                        cm.g3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = s8dVar.c0;
                if (s8dVar.c == 4) {
                    if (s8dVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - s8dVar.W) > 5.0E-4f || Math.abs(f2 - s8dVar.X) > 5.0E-4f || z != s8dVar.a0) {
                            if (z && !s8dVar.a0) {
                                s8dVar.Y = s8dVar.W;
                                s8dVar.Z = s8dVar.X;
                            }
                            if (z != s8dVar.a0) {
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
                                sb.append(s8dVar.V);
                                sb.append(" frozen=");
                                if (s8dVar.m0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                pj4.b(sb.toString());
                            }
                            s8dVar.W = f;
                            s8dVar.X = f2;
                            s8dVar.a0 = z;
                            s8dVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : s8dVar.d(s8dVar.a(), s8dVar.W, s8dVar.X)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = le9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(s8dVar.a().size());
                                m.append(" words cut, text ");
                                m.append(s8dVar.n.length());
                                m.append(" chars");
                                pj4.b(m.toString());
                            }
                        }
                    }
                    cm.g3(this, 50L);
                    return;
                }
                return;
            default:
                if (s8dVar.c != 0) {
                    s8dVar.v();
                    if (s8dVar.c != 0) {
                        cm.g3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

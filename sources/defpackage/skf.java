package defpackage;
public final class skf implements Runnable {
    public final byte a;
    public final ykf b;

    public skf(ykf ykfVar, byte b) {
        this.a = b;
        this.b = ykfVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        ykf ykfVar = this.b;
        switch (b) {
            case 0:
                if (ykfVar.c == 3) {
                    if (!ykfVar.b.c()) {
                        ykfVar.f("draft gone", true);
                        return;
                    } else {
                        nm.i3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = ykfVar.c0;
                if (ykfVar.c == 4) {
                    if (ykfVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - ykfVar.W) > 5.0E-4f || Math.abs(f2 - ykfVar.X) > 5.0E-4f || z != ykfVar.a0) {
                            if (z && !ykfVar.a0) {
                                ykfVar.Y = ykfVar.W;
                                ykfVar.Z = ykfVar.X;
                            }
                            if (z != ykfVar.a0) {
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
                                sb.append(ykfVar.V);
                                sb.append(" frozen=");
                                if (ykfVar.m0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                tg4.b(sb.toString());
                            }
                            ykfVar.W = f;
                            ykfVar.X = f2;
                            ykfVar.a0 = z;
                            ykfVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : ykfVar.d(ykfVar.a(), ykfVar.W, ykfVar.X)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = emb.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(ykfVar.a().size());
                                m.append(" words cut, text ");
                                m.append(ykfVar.n.length());
                                m.append(" chars");
                                tg4.b(m.toString());
                            }
                        }
                    }
                    nm.i3(this, 50L);
                    return;
                }
                return;
            default:
                if (ykfVar.c != 0) {
                    ykfVar.t();
                    if (ykfVar.c != 0) {
                        nm.i3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class fue implements Runnable {
    public final byte a;
    public final lue b;

    public fue(lue lueVar, byte b) {
        this.a = b;
        this.b = lueVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        lue lueVar = this.b;
        switch (b) {
            case 0:
                if (lueVar.c == 3) {
                    if (!lueVar.b.c()) {
                        lueVar.k("draft gone", true);
                        return;
                    } else {
                        an.i3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = lueVar.c0;
                if (lueVar.c == 4) {
                    if (lueVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - lueVar.W) > 5.0E-4f || Math.abs(f2 - lueVar.X) > 5.0E-4f || z != lueVar.a0) {
                            if (z && !lueVar.a0) {
                                lueVar.Y = lueVar.W;
                                lueVar.Z = lueVar.X;
                            }
                            if (z != lueVar.a0) {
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
                                sb.append(lueVar.V);
                                sb.append(" frozen=");
                                if (lueVar.m0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                mk4.b(sb.toString());
                            }
                            lueVar.W = f;
                            lueVar.X = f2;
                            lueVar.a0 = z;
                            lueVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : lueVar.d(lueVar.a(), lueVar.W, lueVar.X)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = ayb.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(lueVar.a().size());
                                l.append(" words cut, text ");
                                l.append(lueVar.n.length());
                                l.append(" chars");
                                mk4.b(l.toString());
                            }
                        }
                    }
                    an.i3(this, 50L);
                    return;
                }
                return;
            default:
                if (lueVar.c != 0) {
                    lueVar.v();
                    if (lueVar.c != 0) {
                        an.i3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

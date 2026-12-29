package defpackage;
public final class mof implements Runnable {
    public final byte a;
    public final sof b;

    public mof(sof sofVar, byte b) {
        this.a = b;
        this.b = sofVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        sof sofVar = this.b;
        switch (b) {
            case 0:
                if (sofVar.c == 3) {
                    if (!sofVar.b.c()) {
                        sofVar.f("draft gone", true);
                        return;
                    } else {
                        nm.i3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = sofVar.c0;
                if (sofVar.c == 4) {
                    if (sofVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - sofVar.W) > 5.0E-4f || Math.abs(f2 - sofVar.X) > 5.0E-4f || z != sofVar.a0) {
                            if (z && !sofVar.a0) {
                                sofVar.Y = sofVar.W;
                                sofVar.Z = sofVar.X;
                            }
                            if (z != sofVar.a0) {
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
                                sb.append(sofVar.V);
                                sb.append(" frozen=");
                                if (sofVar.m0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                ug4.b(sb.toString());
                            }
                            sofVar.W = f;
                            sofVar.X = f2;
                            sofVar.a0 = z;
                            sofVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : sofVar.d(sofVar.a(), sofVar.W, sofVar.X)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = mob.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(sofVar.a().size());
                                m.append(" words cut, text ");
                                m.append(sofVar.n.length());
                                m.append(" chars");
                                ug4.b(m.toString());
                            }
                        }
                    }
                    nm.i3(this, 50L);
                    return;
                }
                return;
            default:
                if (sofVar.c != 0) {
                    sofVar.t();
                    if (sofVar.c != 0) {
                        nm.i3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

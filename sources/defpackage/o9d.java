package defpackage;
public final class o9d implements Runnable {
    public final byte a;
    public final u9d b;

    public o9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                if (u9dVar.c == 3) {
                    if (!u9dVar.b.c()) {
                        u9dVar.j("draft gone", true);
                        return;
                    } else {
                        cn.h3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = u9dVar.c0;
                if (u9dVar.c == 4) {
                    if (u9dVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - u9dVar.W) > 5.0E-4f || Math.abs(f2 - u9dVar.X) > 5.0E-4f || z != u9dVar.a0) {
                            if (z && !u9dVar.a0) {
                                u9dVar.Y = u9dVar.W;
                                u9dVar.Z = u9dVar.X;
                            }
                            if (z != u9dVar.a0) {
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
                                sb.append(u9dVar.V);
                                sb.append(" frozen=");
                                if (u9dVar.m0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                rk4.b(sb.toString());
                            }
                            u9dVar.W = f;
                            u9dVar.X = f2;
                            u9dVar.a0 = z;
                            u9dVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : u9dVar.d(u9dVar.a(), u9dVar.W, u9dVar.X)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = bxb.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(u9dVar.a().size());
                                l.append(" words cut, text ");
                                l.append(u9dVar.n.length());
                                l.append(" chars");
                                rk4.b(l.toString());
                            }
                        }
                    }
                    cn.h3(this, 50L);
                    return;
                }
                return;
            default:
                if (u9dVar.c != 0) {
                    u9dVar.v();
                    if (u9dVar.c != 0) {
                        cn.h3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

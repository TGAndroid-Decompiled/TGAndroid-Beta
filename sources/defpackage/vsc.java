package defpackage;

import android.util.Log;
public final class vsc implements Runnable {
    public final byte a;
    public final zsc b;

    public vsc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                if (zscVar.c == 3) {
                    if (!zscVar.b.c()) {
                        zscVar.k("draft gone", true);
                        return;
                    } else {
                        gl.e3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = zscVar.W;
                if (zscVar.c == 4) {
                    if (zscVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - zscVar.Q) > 5.0E-4f || Math.abs(f2 - zscVar.R) > 5.0E-4f || z != zscVar.U) {
                            if (z && !zscVar.U) {
                                zscVar.S = zscVar.Q;
                                zscVar.T = zscVar.R;
                            }
                            if (z != zscVar.U) {
                                StringBuilder sb = new StringBuilder("field: trim ");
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
                                sb.append(zscVar.P);
                                sb.append(" frozen=");
                                if (zscVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                Log.d("VoiceLive", sb.toString());
                            }
                            zscVar.Q = f;
                            zscVar.R = f2;
                            zscVar.U = z;
                            zscVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : zscVar.j(zscVar.b(), zscVar.Q, zscVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = mm9.l(i, "field: trim applied, ", " of ");
                                l.append(zscVar.b().size());
                                l.append(" words cut, text ");
                                l.append(zscVar.n.length());
                                l.append(" chars");
                                Log.d("VoiceLive", l.toString());
                            }
                        }
                    }
                    gl.e3(this, 50L);
                    return;
                }
                return;
            default:
                if (zscVar.c != 0) {
                    zscVar.u();
                    if (zscVar.c != 0) {
                        gl.e3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

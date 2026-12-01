package defpackage;

import android.util.Log;
public final class ssc implements Runnable {
    public final byte a;
    public final wsc b;

    public ssc(wsc wscVar, byte b) {
        this.a = b;
        this.b = wscVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        wsc wscVar = this.b;
        switch (b) {
            case 0:
                if (wscVar.c == 3) {
                    if (!wscVar.b.c()) {
                        wscVar.k("draft gone", true);
                        return;
                    } else {
                        gl.e3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = wscVar.W;
                if (wscVar.c == 4) {
                    if (wscVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - wscVar.Q) > 5.0E-4f || Math.abs(f2 - wscVar.R) > 5.0E-4f || z != wscVar.U) {
                            if (z && !wscVar.U) {
                                wscVar.S = wscVar.Q;
                                wscVar.T = wscVar.R;
                            }
                            if (z != wscVar.U) {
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
                                sb.append(wscVar.P);
                                sb.append(" frozen=");
                                if (wscVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                Log.d("VoiceLive", sb.toString());
                            }
                            wscVar.Q = f;
                            wscVar.R = f2;
                            wscVar.U = z;
                            wscVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : wscVar.j(wscVar.b(), wscVar.Q, wscVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = jm9.l(i, "field: trim applied, ", " of ");
                                l.append(wscVar.b().size());
                                l.append(" words cut, text ");
                                l.append(wscVar.n.length());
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
                if (wscVar.c != 0) {
                    wscVar.u();
                    if (wscVar.c != 0) {
                        gl.e3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

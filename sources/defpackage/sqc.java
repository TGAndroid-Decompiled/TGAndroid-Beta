package defpackage;

import android.util.Log;
public final class sqc implements Runnable {
    public final byte a;
    public final wqc b;

    public sqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                if (wqcVar.c == 3) {
                    if (!wqcVar.b.c()) {
                        wqcVar.k("draft gone", true);
                        return;
                    } else {
                        hm.d3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = wqcVar.W;
                if (wqcVar.c == 4) {
                    if (wqcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - wqcVar.Q) > 5.0E-4f || Math.abs(f2 - wqcVar.R) > 5.0E-4f || z != wqcVar.U) {
                            if (z && !wqcVar.U) {
                                wqcVar.S = wqcVar.Q;
                                wqcVar.T = wqcVar.R;
                            }
                            if (z != wqcVar.U) {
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
                                sb.append(wqcVar.P);
                                sb.append(" frozen=");
                                if (wqcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                Log.d("VoiceLive", sb.toString());
                            }
                            wqcVar.Q = f;
                            wqcVar.R = f2;
                            wqcVar.U = z;
                            wqcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : wqcVar.j(wqcVar.b(), wqcVar.Q, wqcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = mk9.m(i, "field: trim applied, ", " of ");
                                m.append(wqcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(wqcVar.n.length());
                                m.append(" chars");
                                Log.d("VoiceLive", m.toString());
                            }
                        }
                    }
                    hm.d3(this, 50L);
                    return;
                }
                return;
            default:
                if (wqcVar.c != 0) {
                    wqcVar.u();
                    if (wqcVar.c != 0) {
                        hm.d3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

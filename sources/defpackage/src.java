package defpackage;

import android.util.Log;
public final class src implements Runnable {
    public final byte a;
    public final wrc b;

    public src(wrc wrcVar, byte b) {
        this.a = b;
        this.b = wrcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        wrc wrcVar = this.b;
        switch (b) {
            case 0:
                if (wrcVar.c == 3) {
                    if (!wrcVar.b.c()) {
                        wrcVar.k("draft gone", true);
                        return;
                    } else {
                        hl.e3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = wrcVar.W;
                if (wrcVar.c == 4) {
                    if (wrcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - wrcVar.Q) > 5.0E-4f || Math.abs(f2 - wrcVar.R) > 5.0E-4f || z != wrcVar.U) {
                            if (z && !wrcVar.U) {
                                wrcVar.S = wrcVar.Q;
                                wrcVar.T = wrcVar.R;
                            }
                            if (z != wrcVar.U) {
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
                                sb.append(wrcVar.P);
                                sb.append(" frozen=");
                                if (wrcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                Log.d("VoiceLive", sb.toString());
                            }
                            wrcVar.Q = f;
                            wrcVar.R = f2;
                            wrcVar.U = z;
                            wrcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : wrcVar.j(wrcVar.b(), wrcVar.Q, wrcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = jl9.l(i, "field: trim applied, ", " of ");
                                l.append(wrcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(wrcVar.n.length());
                                l.append(" chars");
                                Log.d("VoiceLive", l.toString());
                            }
                        }
                    }
                    hl.e3(this, 50L);
                    return;
                }
                return;
            default:
                if (wrcVar.c != 0) {
                    wrcVar.u();
                    if (wrcVar.c != 0) {
                        hl.e3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

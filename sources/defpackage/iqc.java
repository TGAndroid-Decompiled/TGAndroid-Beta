package defpackage;

import android.util.Log;
public final class iqc implements Runnable {
    public final byte a;
    public final mqc b;

    public iqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                if (mqcVar.c == 3) {
                    if (!mqcVar.b.c()) {
                        mqcVar.k("draft gone", true);
                        return;
                    } else {
                        gl.e3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = mqcVar.W;
                if (mqcVar.c == 4) {
                    if (mqcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - mqcVar.Q) > 5.0E-4f || Math.abs(f2 - mqcVar.R) > 5.0E-4f || z != mqcVar.U) {
                            if (z && !mqcVar.U) {
                                mqcVar.S = mqcVar.Q;
                                mqcVar.T = mqcVar.R;
                            }
                            if (z != mqcVar.U) {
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
                                sb.append(mqcVar.P);
                                sb.append(" frozen=");
                                if (mqcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                Log.d("VoiceLive", sb.toString());
                            }
                            mqcVar.Q = f;
                            mqcVar.R = f2;
                            mqcVar.U = z;
                            mqcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : mqcVar.j(mqcVar.b(), mqcVar.Q, mqcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = ck9.m(i, "field: trim applied, ", " of ");
                                m.append(mqcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(mqcVar.n.length());
                                m.append(" chars");
                                Log.d("VoiceLive", m.toString());
                            }
                        }
                    }
                    gl.e3(this, 50L);
                    return;
                }
                return;
            default:
                if (mqcVar.c != 0) {
                    mqcVar.u();
                    if (mqcVar.c != 0) {
                        gl.e3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

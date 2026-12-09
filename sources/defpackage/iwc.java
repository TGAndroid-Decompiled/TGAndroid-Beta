package defpackage;
public final class iwc implements Runnable {
    public final byte a;
    public final mwc b;

    public iwc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                if (mwcVar.c == 3) {
                    if (!mwcVar.b.c()) {
                        mwcVar.k("draft gone", true);
                        return;
                    } else {
                        bm.g3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = mwcVar.W;
                if (mwcVar.c == 4) {
                    if (mwcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - mwcVar.Q) > 5.0E-4f || Math.abs(f2 - mwcVar.R) > 5.0E-4f || z != mwcVar.U) {
                            if (z && !mwcVar.U) {
                                mwcVar.S = mwcVar.Q;
                                mwcVar.T = mwcVar.R;
                            }
                            if (z != mwcVar.U) {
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
                                sb.append(mwcVar.P);
                                sb.append(" frozen=");
                                if (mwcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                mf4.b(sb.toString());
                            }
                            mwcVar.Q = f;
                            mwcVar.R = f2;
                            mwcVar.U = z;
                            mwcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : mwcVar.h(mwcVar.b(), mwcVar.Q, mwcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = op9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(mwcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(mwcVar.n.length());
                                m.append(" chars");
                                mf4.b(m.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    return;
                }
                return;
            default:
                if (mwcVar.c != 0) {
                    mwcVar.t();
                    if (mwcVar.c != 0) {
                        bm.g3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

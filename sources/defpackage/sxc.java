package defpackage;
public final class sxc implements Runnable {
    public final byte a;
    public final wxc b;

    public sxc(wxc wxcVar, byte b) {
        this.a = b;
        this.b = wxcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        wxc wxcVar = this.b;
        switch (b) {
            case 0:
                if (wxcVar.c == 3) {
                    if (!wxcVar.b.c()) {
                        wxcVar.k("draft gone", true);
                        return;
                    } else {
                        bm.g3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = wxcVar.W;
                if (wxcVar.c == 4) {
                    if (wxcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - wxcVar.Q) > 5.0E-4f || Math.abs(f2 - wxcVar.R) > 5.0E-4f || z != wxcVar.U) {
                            if (z && !wxcVar.U) {
                                wxcVar.S = wxcVar.Q;
                                wxcVar.T = wxcVar.R;
                            }
                            if (z != wxcVar.U) {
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
                                sb.append(wxcVar.P);
                                sb.append(" frozen=");
                                if (wxcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                zf4.b(sb.toString());
                            }
                            wxcVar.Q = f;
                            wxcVar.R = f2;
                            wxcVar.U = z;
                            wxcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : wxcVar.h(wxcVar.b(), wxcVar.Q, wxcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = ms9.l(i, "VoiceLive: field: trim applied, ", " of ");
                                l.append(wxcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(wxcVar.n.length());
                                l.append(" chars");
                                zf4.b(l.toString());
                            }
                        }
                    }
                    bm.g3(this, 50L);
                    return;
                }
                return;
            default:
                if (wxcVar.c != 0) {
                    wxcVar.t();
                    if (wxcVar.c != 0) {
                        bm.g3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

package defpackage;

import java.util.Locale;
public final class oxc implements Runnable {
    public final byte a;
    public final wxc b;

    public oxc(wxc wxcVar, byte b) {
        this.a = b;
        this.b = wxcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        wxc wxcVar = this.b;
        switch (b) {
            case 0:
                if (wxcVar.c == 2) {
                    if (wxcVar.y == 0) {
                        zf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(wxcVar.y);
                    sb.append(" in=");
                    sb.append(wxcVar.w);
                    sb.append("B out=");
                    sb.append(wxcVar.x);
                    sb.append("B (ratio ");
                    if (wxcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(wxcVar.w / wxcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (wxcVar.F == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    ms9.r(str2, sb);
                    return;
                }
                return;
            case 1:
                if (wxcVar.c == 2) {
                    wxcVar.v();
                    return;
                }
                return;
            case 2:
                wxcVar.t();
                gw1 gw1Var = wxcVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new iya());
                    return;
                }
                return;
            default:
                if (wxcVar.c != 4) {
                    z = false;
                }
                wxcVar.k("field send preview", false);
                nxc nxcVar = wxcVar.L;
                if (nxcVar != null) {
                    qxc qxcVar = new qxc(wxcVar, nxcVar, (byte) 0);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    bm.g3(qxcVar, j);
                    return;
                }
                return;
        }
    }
}

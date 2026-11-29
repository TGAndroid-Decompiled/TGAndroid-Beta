package defpackage;
public final class rz6 implements yt4 {
    public final byte a = 0;
    public final uy6 b;
    public final boolean c;
    public final vz6 d;

    public rz6(vz6 vz6Var, uy6 uy6Var, boolean z) {
        this.d = vz6Var;
        this.b = uy6Var;
        this.c = z;
    }

    @Override
    public final void j(Throwable th) {
        switch (this.a) {
            case 0:
                rid.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    rid.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    rid.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                vz6 vz6Var = this.d;
                ifc.L(vz6Var.t);
                if (this.c) {
                    vz6Var.n(this.b);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        boolean z;
        boolean z2;
        byte b = this.a;
        vz6 vz6Var = this.d;
        boolean z3 = this.c;
        uy6 uy6Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (vz6Var.t.m0(16) && vz6Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!vz6Var.t.m0(31) && !vz6Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    uy6 q = vz6Var.q(uy6Var);
                    ji8 ji8Var = new ji8();
                    ji8Var.a.b(1);
                    ki8 b2 = ji8Var.b();
                    if (!z) {
                        if (!z2) {
                            rid.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            vz6Var.e.getClass();
                            xp5 b3 = pqe.b(new UnsupportedOperationException());
                            b3.b(new zt4(b3, new rz6(vz6Var, q, z3, b2), (byte) 0), new vf2(vz6Var, (byte) 3));
                            return;
                        }
                    }
                    ifc.L(vz6Var.t);
                    if (z3) {
                        vz6Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                axe.b(vz6Var.t, (vy6) obj);
                ifc.L(vz6Var.t);
                if (z3) {
                    vz6Var.n(uy6Var);
                    return;
                }
                return;
        }
    }

    public rz6(vz6 vz6Var, uy6 uy6Var, boolean z, ki8 ki8Var) {
        this.d = vz6Var;
        this.b = uy6Var;
        this.c = z;
    }
}

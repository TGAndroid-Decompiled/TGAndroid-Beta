package defpackage;
public final class r17 implements ov4 {
    public final byte a = 0;
    public final u07 b;
    public final boolean c;
    public final v17 d;

    public r17(v17 v17Var, u07 u07Var, boolean z) {
        this.d = v17Var;
        this.b = u07Var;
        this.c = z;
    }

    @Override
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                bmd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    bmd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    bmd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                v17 v17Var = this.d;
                hic.L(v17Var.t);
                if (this.c) {
                    v17Var.n(this.b);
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
        v17 v17Var = this.d;
        boolean z3 = this.c;
        u07 u07Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (v17Var.t.m0(16) && v17Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!v17Var.t.m0(31) && !v17Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    u07 q = v17Var.q(u07Var);
                    el8 el8Var = new el8();
                    el8Var.a.b(1);
                    fl8 b2 = el8Var.b();
                    if (!z) {
                        if (!z2) {
                            bmd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            v17Var.e.getClass();
                            wr5 b3 = eue.b(new UnsupportedOperationException());
                            b3.b(new pv4(b3, new r17(v17Var, q, z3, b2), (byte) 0), new fg2(v17Var, (byte) 3));
                            return;
                        }
                    }
                    hic.L(v17Var.t);
                    if (z3) {
                        v17Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                k0f.b(v17Var.t, (v07) obj);
                hic.L(v17Var.t);
                if (z3) {
                    v17Var.n(u07Var);
                    return;
                }
                return;
        }
    }

    public r17(v17 v17Var, u07 u07Var, boolean z, fl8 fl8Var) {
        this.d = v17Var;
        this.b = u07Var;
        this.c = z;
    }
}

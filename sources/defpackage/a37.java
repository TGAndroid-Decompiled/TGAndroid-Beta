package defpackage;
public final class a37 implements fw4 {
    public final byte a = 0;
    public final d27 b;
    public final boolean c;
    public final e37 d;

    public a37(e37 e37Var, d27 d27Var, boolean z) {
        this.d = e37Var;
        this.b = d27Var;
        this.c = z;
    }

    @Override
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                hod.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    hod.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    hod.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                e37 e37Var = this.d;
                nkc.L(e37Var.t);
                if (this.c) {
                    e37Var.n(this.b);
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
        e37 e37Var = this.d;
        boolean z3 = this.c;
        d27 d27Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (e37Var.t.m0(16) && e37Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!e37Var.t.m0(31) && !e37Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    d27 q = e37Var.q(d27Var);
                    pn8 pn8Var = new pn8();
                    pn8Var.a.b(1);
                    qn8 b2 = pn8Var.b();
                    if (!z) {
                        if (!z2) {
                            hod.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            e37Var.e.getClass();
                            ot5 b3 = jwe.b(new UnsupportedOperationException());
                            b3.b(new gw4(b3, new a37(e37Var, q, z3, b2), (byte) 0), new ng2(e37Var, (byte) 3));
                            return;
                        }
                    }
                    nkc.L(e37Var.t);
                    if (z3) {
                        e37Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                q2f.b(e37Var.t, (e27) obj);
                nkc.L(e37Var.t);
                if (z3) {
                    e37Var.n(d27Var);
                    return;
                }
                return;
        }
    }

    public a37(e37 e37Var, d27 d27Var, boolean z, qn8 qn8Var) {
        this.d = e37Var;
        this.b = d27Var;
        this.c = z;
    }
}

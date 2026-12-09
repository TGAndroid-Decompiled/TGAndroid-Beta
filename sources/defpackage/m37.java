package defpackage;
public final class m37 implements hw4 {
    public final byte a = 0;
    public final p27 b;
    public final boolean c;
    public final q37 d;

    public m37(q37 q37Var, p27 p27Var, boolean z) {
        this.d = q37Var;
        this.b = p27Var;
        this.c = z;
    }

    @Override
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                ood.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    ood.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    ood.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                q37 q37Var = this.d;
                wkc.L(q37Var.t);
                if (this.c) {
                    q37Var.n(this.b);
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
        q37 q37Var = this.d;
        boolean z3 = this.c;
        p27 p27Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (q37Var.t.m0(16) && q37Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!q37Var.t.m0(31) && !q37Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    p27 q = q37Var.q(p27Var);
                    zn8 zn8Var = new zn8();
                    zn8Var.a.b(1);
                    ao8 b2 = zn8Var.b();
                    if (!z) {
                        if (!z2) {
                            ood.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            q37Var.e.getClass();
                            pt5 b3 = rwe.b(new UnsupportedOperationException());
                            b3.b(new iw4(b3, new m37(q37Var, q, z3, b2), (byte) 0), new og2(q37Var, (byte) 3));
                            return;
                        }
                    }
                    wkc.L(q37Var.t);
                    if (z3) {
                        q37Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                z2f.b(q37Var.t, (q27) obj);
                wkc.L(q37Var.t);
                if (z3) {
                    q37Var.n(p27Var);
                    return;
                }
                return;
        }
    }

    public m37(q37 q37Var, p27 p27Var, boolean z, ao8 ao8Var) {
        this.d = q37Var;
        this.b = p27Var;
        this.c = z;
    }
}

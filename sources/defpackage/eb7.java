package defpackage;
public final class eb7 implements e25 {
    public final byte a = 0;
    public final ha7 b;
    public final boolean c;
    public final ib7 d;

    public eb7(ib7 ib7Var, ha7 ha7Var, boolean z) {
        this.d = ib7Var;
        this.b = ha7Var;
        this.c = z;
    }

    @Override
    public final void g(Throwable th) {
        switch (this.a) {
            case 0:
                j3e.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    j3e.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    j3e.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                ib7 ib7Var = this.d;
                ayc.N(ib7Var.t);
                if (this.c) {
                    ib7Var.n(this.b);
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
        ib7 ib7Var = this.d;
        boolean z3 = this.c;
        ha7 ha7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (ib7Var.t.m0(16) && ib7Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!ib7Var.t.m0(31) && !ib7Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ha7 q = ib7Var.q(ha7Var);
                    zw8 zw8Var = new zw8();
                    zw8Var.a.b(1);
                    ax8 b2 = zw8Var.b();
                    if (!z) {
                        if (!z2) {
                            j3e.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            ib7Var.e.getClass();
                            p06 b3 = ybf.b(new UnsupportedOperationException());
                            b3.b(new f25(b3, new eb7(ib7Var, q, z3, b2), (byte) 0), new dj2(ib7Var, (byte) 2));
                            return;
                        }
                    }
                    ayc.N(ib7Var.t);
                    if (z3) {
                        ib7Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                eif.b(ib7Var.t, (ia7) obj);
                ayc.N(ib7Var.t);
                if (z3) {
                    ib7Var.n(ha7Var);
                    return;
                }
                return;
        }
    }

    public eb7(ib7 ib7Var, ha7 ha7Var, boolean z, ax8 ax8Var) {
        this.d = ib7Var;
        this.b = ha7Var;
        this.c = z;
    }
}

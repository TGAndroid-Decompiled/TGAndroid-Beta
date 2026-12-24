package defpackage;
public final class e57 implements cx4 {
    public final byte a = 0;
    public final g47 b;
    public final boolean c;
    public final i57 d;

    public e57(i57 i57Var, g47 g47Var, boolean z) {
        this.d = i57Var;
        this.b = g47Var;
        this.c = z;
    }

    @Override
    public final void m(Throwable th) {
        switch (this.a) {
            case 0:
                rtd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    rtd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    rtd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                i57 i57Var = this.d;
                spc.L(i57Var.t);
                if (this.c) {
                    i57Var.n(this.b);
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
        i57 i57Var = this.d;
        boolean z3 = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (i57Var.t.m0(16) && i57Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!i57Var.t.m0(31) && !i57Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    g47 q = i57Var.q(g47Var);
                    lq8 lq8Var = new lq8();
                    lq8Var.a.b(1);
                    mq8 b2 = lq8Var.b();
                    if (!z) {
                        if (!z2) {
                            rtd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            i57Var.e.getClass();
                            yu5 b3 = v1f.b(new UnsupportedOperationException());
                            b3.b(new dx4(b3, new e57(i57Var, q, z3, b2), (byte) 0), new wg2(i57Var, (byte) 3));
                            return;
                        }
                    }
                    spc.L(i57Var.t);
                    if (z3) {
                        i57Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                e8f.b(i57Var.t, (h47) obj);
                spc.L(i57Var.t);
                if (z3) {
                    i57Var.n(g47Var);
                    return;
                }
                return;
        }
    }

    public e57(i57 i57Var, g47 g47Var, boolean z, mq8 mq8Var) {
        this.d = i57Var;
        this.b = g47Var;
        this.c = z;
    }
}

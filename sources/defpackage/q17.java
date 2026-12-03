package defpackage;
public final class q17 implements nv4 {
    public final byte a = 0;
    public final t07 b;
    public final boolean c;
    public final u17 d;

    public q17(u17 u17Var, t07 t07Var, boolean z) {
        this.d = u17Var;
        this.b = t07Var;
        this.c = z;
    }

    @Override
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                amd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    amd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    amd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                u17 u17Var = this.d;
                gic.L(u17Var.t);
                if (this.c) {
                    u17Var.n(this.b);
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
        u17 u17Var = this.d;
        boolean z3 = this.c;
        t07 t07Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (u17Var.t.m0(16) && u17Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!u17Var.t.m0(31) && !u17Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    t07 q = u17Var.q(t07Var);
                    dl8 dl8Var = new dl8();
                    dl8Var.a.b(1);
                    el8 b2 = dl8Var.b();
                    if (!z) {
                        if (!z2) {
                            amd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            u17Var.e.getClass();
                            vr5 b3 = due.b(new UnsupportedOperationException());
                            b3.b(new ov4(b3, new q17(u17Var, q, z3, b2), (byte) 0), new fg2(u17Var, (byte) 3));
                            return;
                        }
                    }
                    gic.L(u17Var.t);
                    if (z3) {
                        u17Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                j0f.b(u17Var.t, (u07) obj);
                gic.L(u17Var.t);
                if (z3) {
                    u17Var.n(t07Var);
                    return;
                }
                return;
        }
    }

    public q17(u17 u17Var, t07 t07Var, boolean z, el8 el8Var) {
        this.d = u17Var;
        this.b = t07Var;
        this.c = z;
    }
}

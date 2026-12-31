package defpackage;
public final class j17 implements jv4 {
    public final byte a = 0;
    public final l07 b;
    public final boolean c;
    public final n17 d;

    public j17(n17 n17Var, l07 l07Var, boolean z) {
        this.d = n17Var;
        this.b = l07Var;
        this.c = z;
    }

    @Override
    public final void o(Throwable th) {
        switch (this.a) {
            case 0:
                log.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    log.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    log.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                n17 n17Var = this.d;
                pjf.N(n17Var.t);
                if (this.c) {
                    n17Var.n(this.b);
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
        n17 n17Var = this.d;
        boolean z3 = this.c;
        l07 l07Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (n17Var.t.m0(16) && n17Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!n17Var.t.m0(31) && !n17Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    l07 q = n17Var.q(l07Var);
                    il8 il8Var = new il8();
                    il8Var.a.c(1);
                    jl8 b2 = il8Var.b();
                    if (!z) {
                        if (!z2) {
                            log.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            n17Var.e.getClass();
                            kr5 b3 = hyh.b(new UnsupportedOperationException());
                            b3.b(new kv4(b3, new j17(n17Var, q, z3, b2), (byte) 0), new xe2(n17Var, (byte) 2));
                            return;
                        }
                    }
                    pjf.N(n17Var.t);
                    if (z3) {
                        n17Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                z3i.b(n17Var.t, (m07) obj);
                pjf.N(n17Var.t);
                if (z3) {
                    n17Var.n(l07Var);
                    return;
                }
                return;
        }
    }

    public j17(n17 n17Var, l07 l07Var, boolean z, jl8 jl8Var) {
        this.d = n17Var;
        this.b = l07Var;
        this.c = z;
    }
}

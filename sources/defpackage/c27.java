package defpackage;
public final class c27 implements xv4 {
    public final byte a = 0;
    public final f17 b;
    public final boolean c;
    public final g27 d;

    public c27(g27 g27Var, f17 f17Var, boolean z) {
        this.d = g27Var;
        this.b = f17Var;
        this.c = z;
    }

    @Override
    public final void j(Throwable th) {
        switch (this.a) {
            case 0:
                qnd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    qnd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    qnd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                g27 g27Var = this.d;
                wjc.L(g27Var.t);
                if (this.c) {
                    g27Var.n(this.b);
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
        g27 g27Var = this.d;
        boolean z3 = this.c;
        f17 f17Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (g27Var.t.m0(16) && g27Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!g27Var.t.m0(31) && !g27Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    f17 q = g27Var.q(f17Var);
                    lm8 lm8Var = new lm8();
                    lm8Var.a.b(1);
                    mm8 b2 = lm8Var.b();
                    if (!z) {
                        if (!z2) {
                            qnd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            g27Var.e.getClass();
                            es5 b3 = tve.b(new UnsupportedOperationException());
                            b3.b(new yv4(b3, new c27(g27Var, q, z3, b2), (byte) 0), new fg2(g27Var, (byte) 3));
                            return;
                        }
                    }
                    wjc.L(g27Var.t);
                    if (z3) {
                        g27Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                a2f.b(g27Var.t, (g17) obj);
                wjc.L(g27Var.t);
                if (z3) {
                    g27Var.n(f17Var);
                    return;
                }
                return;
        }
    }

    public c27(g27 g27Var, f17 f17Var, boolean z, mm8 mm8Var) {
        this.d = g27Var;
        this.b = f17Var;
        this.c = z;
    }
}
